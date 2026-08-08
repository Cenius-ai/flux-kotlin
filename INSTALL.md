# Flux — Installation Guide

## Prerequisites

- **JDK 21** (Temurin 21.0.11+)
- **curl** (for downloading assets)

## Step-by-step Installation

### 1. Clone and enter the project
```bash
cd flux
```

### 2. Run the installer
```bash
bash install.sh
```

This script performs the following (all non-interactive):
- Downloads the Tailwind CSS standalone CLI (v3.4.17) if not already present
- Compiles Tailwind CSS from `src/main/resources/static/css/input.css` → `output.css`
- Downloads Google Fonts (Urbanist + Mulish) as local .woff2 files into `src/main/resources/static/fonts/`
- Generates `fonts.css` with local @font-face declarations
- Compiles the Kotlin application via `sh gradlew classes`

### 3. Start the server
```bash
sh gradlew run --console=plain
```

The server binds `0.0.0.0:8080` (or `$PORT` if set).

### 4. Open in browser
Visit **http://localhost:8080**

## Environment Variables

| Variable | Default | Description |
|----------|---------|-------------|
| `PORT`   | `8080`  | Server port  |

No other environment variables are required. The app boots with zero configuration.

## Seed Data

On startup, 5 demo events are automatically seeded with realistic titles, dates, locations, and ticket prices. The seed is idempotent — safe to re-run.

## Demo Login

Navigate to `/admin/login` and use:
- **Username:** `cenius` / **Password:** `cenius`
- **Username:** `admin` / **Password:** `admin123`
