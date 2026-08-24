# Flux — production-ready Kotlin/Ktor e-commerce storefront starter

A Kotlin/Ktor e-commerce storefront, open-source and ready to self-host: that's **Flux**. A web-based conference event management and ticketing application built with Ktor, offering event browsing, detail viewing, and guest checkout with mock payment. Flux ships complete — source, design assets, seed data — under the Apache-2.0 license; no cloud account needed. [Remix Flux on cenius.ai](https://cenius.ai/marketplace/p/flux-2?ref=gh&utm_campaign=flux-kotlin) for a custom build.


[![License: Apache 2.0](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE) ![Stack](https://img.shields.io/badge/Stack-Kotlin%2FKtor-3b82f6) [![Built with cenius.ai](https://img.shields.io/badge/Built%20with-cenius.ai-8b5cf6)](https://cenius.ai)

[![Open in cenius.ai](https://img.shields.io/badge/▶%20Open%20%26%20edit%20in-cenius.ai-8b5cf6?style=for-the-badge)](https://cenius.ai/marketplace/p/flux-2?ref=gh&utm_campaign=flux-kotlin)

> **▶ [Open & edit in cenius.ai](https://cenius.ai/marketplace/p/flux-2?ref=gh&utm_campaign=flux-kotlin)** — one click to an editable workspace: describe changes in plain English, get an instant preview, one-click deploy and host. Modifications made on the platform come with full rebrand & relicense rights.

_Local clone? See [Quick start](#quick-start) below. cenius.ai is the zero-setup path._

## Demo

![Flux — e-commerce storefront](.github/media/poster.png)

![Flux demo — e-commerce storefront built with Kotlin/Ktor](.github/media/hero_flagship.gif)

▶ **[See it in action](https://cenius.ai/marketplace/p/flux-2?ref=gh&utm_campaign=flux-kotlin)** — full demo on the project page · [MP4](.github/media/demo.mp4)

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

Open the repo and you'll find a complete Kotlin/Ktor application (37 files). Top-level layout: `gradle/`, `src/`. Dependency management and data seeding are both handled by `./install.sh` — run it once, then start the server. Installation walkthrough: [`INSTALL.md`](INSTALL.md).

## FAQ

### How do I run Flux on my own server?

Pull the repo, run `./install.sh`, and you are up — the script installs packages and pre-seeds the database. [`INSTALL.md`](INSTALL.md) covers any platform-specific tweaks.

### Is it possible to white-label Flux for a client?

Yes. You can edit the source directly under the MIT license, or [remix it on cenius.ai](https://cenius.ai/marketplace/p/flux-2?ref=gh&utm_campaign=flux-kotlin) — the platform route grants full rebrand and relicense rights over your derivative.

### How can I customize Flux without editing code?

Non-developers can use [cenius.ai](https://cenius.ai/marketplace/p/flux-2?ref=gh&utm_campaign=flux-kotlin) to make changes. Describe your goal in everyday language and the platform delivers an updated, ready-to-run project — zero coding on your part.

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
