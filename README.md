# Flux — production-ready Kotlin/Ktor e-commerce storefront starter

**Flux** is a free, open-source e-commerce storefront built with Kotlin/Ktor. A web-based conference event management and ticketing application built with Ktor, offering event browsing, detail viewing, and guest checkout with mock payment. Run it locally, deploy it as a self-hosted e-commerce storefront, or [remix it on cenius.ai](https://cenius.ai/marketplace/p/flux-2?ref=gh&utm_campaign=flux-kotlin) to make it your own — the whole application (code, design, seeded demo data) ships in this repository under the Apache-2.0 license.

[![License: Apache 2.0](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE) ![Stack](https://img.shields.io/badge/Stack-Kotlin%2FKtor-3b82f6) [![Built with cenius.ai](https://img.shields.io/badge/Built%20with-cenius.ai-8b5cf6)](https://cenius.ai)

[![Open in cenius.ai](https://img.shields.io/badge/▶%20Open%20%26%20edit%20in-cenius.ai-8b5cf6?style=for-the-badge)](https://cenius.ai/marketplace/p/flux-2?ref=gh&utm_campaign=flux-kotlin)

> **▶ [Open & edit in cenius.ai](https://cenius.ai/marketplace/p/flux-2?ref=gh&utm_campaign=flux-kotlin)** — one click to an editable workspace: describe changes in plain English, get an instant preview, one-click deploy and host. Modifications made on the platform come with full rebrand & relicense rights.

_Local clone? See [Quick start](#quick-start) below. cenius.ai is the zero-setup path._

## Demo

![Flux — e-commerce storefront](.github/media/poster.png)

![Flux demo — e-commerce storefront built with Kotlin/Ktor](.github/media/hero_flagship.gif)

▶ **[Watch the full demo video](https://cenius.ai/marketplace/p/flux-2?ref=gh&utm_campaign=flux-kotlin)** — the complete walkthrough, playing on the project's cenius.ai page · [MP4 file](.github/media/demo.mp4)

## Screenshots

<img src=".github/media/shot-1.png" width="32%" alt="Flux e-commerce storefront screenshot 1"/> <img src=".github/media/shot-2.png" width="32%" alt="Flux e-commerce storefront screenshot 2"/> <img src=".github/media/shot-3.png" width="32%" alt="Flux e-commerce storefront screenshot 3"/>

## Features

- Browse Events
- View Event Details
- Guest Checkout
- Admin Authentication
- Admin Event Management (CRUD)

## Quick start

```bash
./install.sh   # installs dependencies + seeds demo data
```

See [`INSTALL.md`](INSTALL.md) for full setup and usage instructions.

## Usage guide

### Starting the Application

Launch the server using the Gradle Wrapper:

```bash
./gradlew run
```

### Accessing the Web Interface

Open a web browser and navigate to the application’s base URL (default: `http://localhost:8080`). The exact port may differ if you have overridden it in `application.conf` or via `-Dktor.deployment.port`.

### Features

- **Conference Ticketing** – Browse events, view details, and proceed through the checkout flow.
- **Demo Data** – When running for the first time the application seeds itself with sample conferences and tickets, so you can immediately explore functionality.
- **Light/Dark Themes** – The UI automatically adapts; you can toggle between light and dark mode using the theme switcher (if implemented in the frontend).

### Environment Variables

Customise behaviour by setting the environment variables listed in the README before starting the server. For example, `TW_VERSION` and `TW_URL` control the Tailwind CSS processing pipeline.

### Stopping the Server

Press `Ctrl+C` in the terminal where the server is running.

### Additional Configuration

Server settings (including port, host, and session parameters) are defined in `src/main/resources/application.conf`. Modify this file to adjust the behaviour.

_Full guide: [`USAGE.md`](USAGE.md)_

## Architecture

Kotlin/Ktor application, delivered as a complete, runnable project (50 files). Top-level layout: `gradle/`, `src/`. `install.sh` provisions dependencies and seeds demo data, so the app boots with something to show. Setup details live in [`INSTALL.md`](INSTALL.md).

## FAQ

### How do I run Flux on my own server?

Everything you need ships in this repo: clone it, run `./install.sh` to install dependencies and seed demo data, then follow [`INSTALL.md`](INSTALL.md) to start it. No external services required.

### Is white-labeling Flux allowed?

Yes. You can edit the source directly under the MIT license, or [remix it on cenius.ai](https://cenius.ai/marketplace/p/flux-2?ref=gh&utm_campaign=flux-kotlin) — the platform route grants full rebrand and relicense rights over your derivative.

### How can I customize Flux without editing code?

Yes — [load it on cenius.ai](https://cenius.ai/marketplace/p/flux-2?ref=gh&utm_campaign=flux-kotlin), describe the change in plain English, and you get back a new downloadable build with the modification applied.

### What is Flux built with?

Flux is a Kotlin/Ktor application — and this repository holds the complete, runnable source, not a stripped-down sample. Highlights include admin Authentication.

### Can I use Flux in a commercial project?

Yes — it ships under the Apache-2.0 license, which permits commercial use, modification and redistribution. The full text is in [LICENSE](LICENSE).

## License & rebranding

Released under the [Apache License 2.0](LICENSE) (© 2026 Cenius AI) — free for personal and commercial use. The Cenius name/logo are trademarks (see NOTICE).

**Need a customized version?** [Remix this app on cenius.ai](https://cenius.ai/marketplace/p/flux-2?ref=gh&utm_campaign=flux-kotlin) — modifications made on the platform come with **full rebrand & relicense rights** over your derivative.

## Built with cenius.ai

This entire application — code, design, seeded demo data — was generated on **[cenius.ai](https://cenius.ai)** from a plain-English description.

- 🚀 [Build your own app on cenius.ai](https://cenius.ai)
- 🎛️ [Remix Flux on the marketplace](https://cenius.ai/marketplace/p/flux-2?ref=gh&utm_campaign=flux-kotlin) — open it in a workspace, prompt for changes, and ship your own version.

More open-source apps: [the Cenius-ai catalog](https://github.com/Cenius-ai) · [showcase index](https://github.com/Cenius-ai/showcase)
