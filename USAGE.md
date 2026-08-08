# Usage

## Starting the Application

Launch the server using the Gradle Wrapper:

```bash
./gradlew run
```

## Accessing the Web Interface

Open a web browser and navigate to the application’s base URL (default: `http://localhost:8080`). The exact port may differ if you have overridden it in `application.conf` or via `-Dktor.deployment.port`.

## Features

- **Conference Ticketing** – Browse events, view details, and proceed through the checkout flow.
- **Demo Data** – When running for the first time the application seeds itself with sample conferences and tickets, so you can immediately explore functionality.
- **Light/Dark Themes** – The UI automatically adapts; you can toggle between light and dark mode using the theme switcher (if implemented in the frontend).

## Environment Variables

Customise behaviour by setting the environment variables listed in the README before starting the server. For example, `TW_VERSION` and `TW_URL` control the Tailwind CSS processing pipeline.

## Stopping the Server

Press `Ctrl+C` in the terminal where the server is running.

## Additional Configuration

Server settings (including port, host, and session parameters) are defined in `src/main/resources/application.conf`. Modify this file to adjust the behaviour.