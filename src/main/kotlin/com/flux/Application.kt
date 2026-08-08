package com.flux

import com.flux.data.EventStore
import com.flux.routes.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.sessions.*
import io.ktor.http.*
import io.ktor.server.http.content.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.html.*

fun main() {
    EventStore.seedIfEmpty()

    val port = System.getenv("PORT")?.toIntOrNull() ?: 8080

    embeddedServer(Netty, port = port, host = "0.0.0.0") {
        install(ContentNegotiation) { json() }

        install(Sessions) {
            cookie<AdminSession>("FLUX_SESSION") {
                cookie.path = "/"
                cookie.httpOnly = true
            }
        }

        install(StatusPages) {
            exception<Throwable> { call, cause ->
                cause.printStackTrace()
                call.respondText(
                    contentType = ContentType.Text.Html,
                    status = HttpStatusCode.InternalServerError,
                    text = """<!DOCTYPE html><html lang="en"><head><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>Error — Flux</title><style>body{font-family:system-ui,sans-serif;display:flex;align-items:center;justify-content:center;min-height:100vh;margin:0;background:#f7fcf5;color:#0e150c}main{text-align:center;padding:2rem}h1{font-size:2rem;margin-bottom:.5rem}p{color:#5d665b}</style></head><body><main><h1>Something went wrong</h1><p>An unexpected error occurred. Please try again.</p><p><a href="/" style="color:#399d57">Back to Events</a></p></main></body></html>"""
                )
            }
        }

        routing {
            staticResources("/static", "static")

            eventRoutes()
            checkoutRoutes()
            adminAuthRoutes()
            adminEventRoutes()

            get("{...}") {
                call.respondText(
                    contentType = ContentType.Text.Html,
                    status = HttpStatusCode.NotFound,
                    text = com.flux.template.baseLayout("Page Not Found") {
                        div {
                            classes = setOf("max-w-7xl", "mx-auto", "px-4", "sm:px-6", "lg:px-8", "py-20", "text-center")
                            div { classes = setOf("text-7xl", "mb-6"); +"🔍" }
                            h1 { classes = setOf("font-heading", "text-3xl", "font-bold", "text-foreground", "mb-3"); +"Page not found" }
                            p { classes = setOf("text-muted-foreground", "mb-8"); +"The page you're looking for doesn't exist." }
                            a(href = "/") { classes = setOf("inline-flex", "items-center", "gap-2", "px-6", "py-3", "bg-accent", "text-on-accent", "rounded-xl", "font-semibold"); +"← Back to Events" }
                        }
                    }
                )
            }
        }
    }.start(wait = true)
}
