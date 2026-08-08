#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

echo "=== Flux: Install ==="

# --- Tailwind CSS standalone CLI ---
TW_VERSION="3.4.17"
TW_BIN="tailwindcss-linux-x64"
TW_URL="https://github.com/tailwindlabs/tailwindcss/releases/download/v${TW_VERSION}/${TW_BIN}"

if [ ! -f "$TW_BIN" ]; then
    echo "Downloading Tailwind CSS CLI v${TW_VERSION}..."
    curl -sSL "$TW_URL" -o "$TW_BIN"
    chmod +x "$TW_BIN"
fi

echo "Building Tailwind CSS..."
./"$TW_BIN" -i src/main/resources/static/css/input.css -o src/main/resources/static/css/output.css --minify 2>&1

# --- Google Fonts (Urbanist + Mulish) ---
FONTS_DIR="src/main/resources/static/fonts"
FONTS_CSS="src/main/resources/static/css/fonts.css"
GF_CSS_URL="https://fonts.googleapis.com/css2?family=Urbanist:wght@400;600;700&family=Mulish:wght@400;500;700&display=swap"

mkdir -p "$FONTS_DIR"

echo "Downloading Google Fonts CSS..."
GF_CSS=$(curl -sS -H "User-Agent: Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36" "$GF_CSS_URL")

# Extract unique woff2 URLs
URLS=$(echo "$GF_CSS" | grep -oP 'url\(\K[^)]+' | sort -u)

# Download each font file
for url in $URLS; do
    fname=$(basename "$url" | cut -d'?' -f1)
    if [ ! -f "$FONTS_DIR/$fname" ]; then
        echo "  Downloading $fname..."
        curl -sSL "$url" -o "$FONTS_DIR/$fname"
    fi
done

# Rewrite URLs to local paths and write fonts.css
echo "$GF_CSS" | while IFS= read -r line; do
    if echo "$line" | grep -q 'url('; then
        url_part=$(echo "$line" | grep -oP 'url\(\K[^)]+')
        fname=$(basename "$url_part" | cut -d'?' -f1)
        echo "$line" | sed "s|url($url_part)|url(/static/fonts/$fname)|"
    else
        echo "$line"
    fi
done > "$FONTS_CSS"

echo "Fonts downloaded and CSS generated."

# --- Gradle build ---
echo "Compiling Kotlin application..."
sh gradlew classes 2>&1

echo ""
echo "=== Install complete ==="
echo "Run the server with: sh gradlew run --console=plain"
echo "Then visit http://localhost:8080"
