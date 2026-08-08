package com.flux.routes

import com.flux.data.EventStore
import com.flux.template.baseLayout
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.html.*

fun Route.eventRoutes() {
    get("/") {
        val events = EventStore.upcomingEvents()
        call.respondText(
            baseLayout("Events") {
                section {
                    classes = setOf("relative", "overflow-hidden", "bg-gradient-to-b", "from-muted/80", "to-background", "py-16", "sm:py-24")
                    div {
                        classes = setOf("max-w-7xl", "mx-auto", "px-4", "sm:px-6", "lg:px-8")
                        div {
                            classes = setOf("max-w-2xl")
                            div {
                                classes = setOf("inline-block", "-rotate-3", "border-2", "border-accent", "bg-card", "px-4", "py-1.5", "rounded-lg", "mb-6")
                                span {
                                    classes = setOf("text-sm", "font-semibold", "text-accent", "font-heading")
                                    +"✦ Live Events"
                                }
                            }
                            h1 {
                                classes = setOf("font-heading", "text-4xl", "sm:text-5xl", "lg:text-6xl", "font-bold", "text-foreground", "leading-tight", "mb-4")
                                +"Discover"
                                br {}
                                +"extraordinary events"
                            }
                            p {
                                classes = setOf("text-lg", "sm:text-xl", "text-muted-foreground", "max-w-xl")
                                +"Browse upcoming conferences and secure your spot with our streamlined ticketing. No account needed — just pick, pay, and go."
                            }
                        }
                    }
                }

                section {
                    classes = setOf("max-w-7xl", "mx-auto", "px-4", "sm:px-6", "lg:px-8", "py-12", "sm:py-16")
                    if (events.isEmpty()) {
                        div {
                            classes = setOf("text-center", "py-20")
                            div { classes = setOf("text-6xl", "mb-4"); +"📅" }
                            h2 { classes = setOf("font-heading", "text-2xl", "font-bold", "text-foreground", "mb-2"); +"No events found" }
                            p { classes = setOf("text-muted-foreground"); +"Check back soon for upcoming conferences and events." }
                        }
                    } else {
                        div {
                            classes = setOf("grid", "grid-cols-1", "md:grid-cols-2", "lg:grid-cols-3", "gap-6", "lg:gap-8")
                            events.forEach { event ->
                                a(href = "/events/${event.id}") {
                                    classes = setOf("group", "block", "bg-card", "rounded-2xl", "border", "border-border", "overflow-hidden", "transition-all", "duration-200", "hover:shadow-lg", "hover:border-accent/50", "hover:-translate-y-1")
                                    div {
                                        classes = setOf("h-48", "bg-gradient-to-br", "from-accent/20", "to-accent/5", "flex", "items-center", "justify-center", "relative", "overflow-hidden")
                                        span { classes = setOf("text-4xl", "opacity-60"); +"🎪" }
                                        if (event.availableTickets <= 10) {
                                            div {
                                                classes = setOf("absolute", "top-3", "right-3", "bg-destructive/90", "text-on-destructive", "text-xs", "font-semibold", "px-2.5", "py-1", "rounded-full")
                                                +"Only ${event.availableTickets} left"
                                            }
                                        }
                                    }
                                    div {
                                        classes = setOf("p-5")
                                        p { classes = setOf("text-xs", "font-semibold", "text-accent", "uppercase", "tracking-wider", "mb-2", "font-heading"); +event.date }
                                        h3 { classes = setOf("font-heading", "text-lg", "font-bold", "text-foreground", "group-hover:text-accent", "transition-colors", "mb-2", "leading-snug"); +event.title }
                                        p {
                                            classes = setOf("text-sm", "text-muted-foreground", "mb-4", "flex", "items-center", "gap-1.5")
                                            span { classes = setOf("inline-block", "w-1.5", "h-1.5", "rounded-full", "bg-accent") }
                                            +event.location
                                        }
                                        div {
                                            classes = setOf("flex", "items-center", "justify-between", "pt-3", "border-t", "border-border")
                                            span { classes = setOf("text-lg", "font-bold", "text-foreground", "font-heading"); +"$${String.format("%.2f", event.ticketPrice)}" }
                                            span { classes = setOf("inline-flex", "items-center", "gap-1", "text-sm", "font-medium", "text-accent", "group-hover:underline"); +"View Details"; span { classes = setOf("text-xs"); +"→" } }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            },
            ContentType.Text.Html
        )
    }

    get("/events/{id}") {
        val id = call.parameters["id"]?.toIntOrNull()
        val event = id?.let { EventStore.eventById(it) }

        if (event == null) {
            call.respondText(
                baseLayout("Not Found") {
                    div {
                        classes = setOf("max-w-7xl", "mx-auto", "px-4", "sm:px-6", "lg:px-8", "py-20", "text-center")
                        div { classes = setOf("text-7xl", "mb-6"); +"🔍" }
                        h1 { classes = setOf("font-heading", "text-3xl", "font-bold", "text-foreground", "mb-3"); +"Event not found" }
                        p { classes = setOf("text-muted-foreground", "mb-8"); +"The event you're looking for doesn't exist or may have been removed." }
                        a(href = "/") { classes = setOf("inline-flex", "items-center", "gap-2", "px-6", "py-3", "bg-accent", "text-on-accent", "rounded-xl", "font-semibold", "transition-all", "hover:opacity-90", "active:scale-95"); +"← Back to Events" }
                    }
                },
                ContentType.Text.Html
            )
            return@get
        }

        call.respondText(
            baseLayout(event.title) {
                div {
                    classes = setOf("max-w-4xl", "mx-auto", "px-4", "sm:px-6", "lg:px-8", "py-10", "sm:py-16")
                    a(href = "/") { classes = setOf("inline-flex", "items-center", "gap-1.5", "text-sm", "text-muted-foreground", "hover:text-accent", "transition-colors", "mb-8"); +"← Back to all events" }
                    div {
                        classes = setOf("grid", "lg:grid-cols-5", "gap-8", "lg:gap-12")
                        div {
                            classes = setOf("lg:col-span-2")
                            div {
                                classes = setOf("aspect-[4/3]", "bg-gradient-to-br", "from-accent/20", "to-accent/5", "rounded-2xl", "flex", "items-center", "justify-center", "mb-6")
                                span { classes = setOf("text-6xl", "opacity-60"); +"🎪" }
                            }
                            div {
                                classes = setOf("grid", "grid-cols-2", "gap-3")
                                div { classes = setOf("bg-muted/50", "rounded-xl", "p-4"); p { classes = setOf("text-xs", "text-muted-foreground", "uppercase", "tracking-wider", "font-semibold", "mb-1"); +"Date" }; p { classes = setOf("text-sm", "font-bold", "text-foreground", "font-heading"); +event.date } }
                                div { classes = setOf("bg-muted/50", "rounded-xl", "p-4"); p { classes = setOf("text-xs", "text-muted-foreground", "uppercase", "tracking-wider", "font-semibold", "mb-1"); +"Location" }; p { classes = setOf("text-sm", "font-bold", "text-foreground", "font-heading"); +event.location } }
                                div { classes = setOf("bg-muted/50", "rounded-xl", "p-4"); p { classes = setOf("text-xs", "text-muted-foreground", "uppercase", "tracking-wider", "font-semibold", "mb-1"); +"Price" }; p { classes = setOf("text-sm", "font-bold", "text-foreground", "font-heading"); +"$${String.format("%.2f", event.ticketPrice)}" } }
                                div { classes = setOf("bg-muted/50", "rounded-xl", "p-4", if (event.availableTickets <= 10) "ring-2 ring-destructive/30" else ""); p { classes = setOf("text-xs", "text-muted-foreground", "uppercase", "tracking-wider", "font-semibold", "mb-1"); +"Available" }; p { classes = setOf("text-sm", "font-bold", "font-heading", if (event.availableTickets <= 10) "text-destructive" else "text-foreground"); +"${event.availableTickets} tickets" } }
                            }
                        }
                        div {
                            classes = setOf("lg:col-span-3", "flex", "flex-col")
                            div { classes = setOf("mb-2"); span { classes = setOf("inline-block", "text-xs", "font-semibold", "text-accent", "uppercase", "tracking-wider", "font-heading"); +event.date } }
                            h1 { classes = setOf("font-heading", "text-3xl", "sm:text-4xl", "font-bold", "text-foreground", "mb-6", "leading-tight"); +event.title }
                            div {
                                classes = setOf("prose", "prose-sm", "max-w-none", "text-muted-foreground", "mb-8", "leading-relaxed", "space-y-4")
                                event.description.split("\n").filter { it.isNotBlank() }.forEach { paragraph ->
                                    p { classes = setOf("text-base", "leading-relaxed"); +paragraph.trim() }
                                }
                            }
                            div {
                                classes = setOf("mt-auto", "pt-6", "border-t", "border-border")
                                if (event.availableTickets > 0) {
                                    a(href = "/events/${event.id}/checkout") {
                                        classes = setOf("inline-flex", "items-center", "gap-2", "px-8", "py-4", "bg-accent", "text-on-accent", "rounded-xl", "font-semibold", "text-lg", "transition-all", "hover:opacity-90", "active:scale-95", "shadow-lg", "shadow-accent/25")
                                        +"Purchase Tickets →"
                                    }
                                } else {
                                    div { classes = setOf("inline-flex", "items-center", "gap-2", "px-8", "py-4", "bg-muted", "text-muted-foreground", "rounded-xl", "font-semibold", "text-lg"); +"Sold Out" }
                                }
                            }
                        }
                    }
                }
            },
            ContentType.Text.Html
        )
    }
}
