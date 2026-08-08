package com.flux.routes

import com.flux.data.EventStore
import com.flux.model.Event
import com.flux.template.baseLayout
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.sessions.*
import kotlinx.html.*

fun Route.adminEventRoutes() {
    suspend fun ApplicationCall.requireAdmin(): AdminSession? {
        val session = sessions.get<AdminSession>()
        if (session == null) {
            respondRedirect("/admin/login")
            return null
        }
        return session
    }

    get("/admin/events") {
        val session = call.requireAdmin() ?: return@get
        val events = EventStore.allEvents()

        call.respondText(
            baseLayout("Manage Events", currentPath = "/admin/events", isAdmin = true) {
                div {
                    classes = setOf("max-w-7xl", "mx-auto", "px-4", "sm:px-6", "lg:px-8", "py-10", "sm:py-16")
                    div {
                        classes = setOf("flex", "flex-col", "sm:flex-row", "items-start", "sm:items-center", "justify-between", "gap-4", "mb-8")
                        div {
                            h1 { classes = setOf("font-heading", "text-3xl", "sm:text-4xl", "font-bold", "text-foreground", "mb-1"); +"Manage Events" }
                            p { classes = setOf("text-muted-foreground"); +"${events.size} events total — create, edit, or remove events" }
                        }
                        a(href = "/admin/events/create") {
                            classes = setOf("inline-flex", "items-center", "gap-2", "px-5", "py-3", "bg-accent", "text-on-accent", "rounded-xl", "font-semibold", "transition-all", "hover:opacity-90", "active:scale-95", "shadow-lg", "shadow-accent/25")
                            span { +"+" }; +"New Event"
                        }
                    }
                    if (events.isEmpty()) {
                        div {
                            classes = setOf("text-center", "py-20", "bg-muted/30", "rounded-2xl", "border", "border-border")
                            div { classes = setOf("text-5xl", "mb-4"); +"📋" }
                            h2 { classes = setOf("font-heading", "text-xl", "font-bold", "text-foreground", "mb-2"); +"No events yet" }
                            p { classes = setOf("text-muted-foreground", "mb-6"); +"Create your first event to get started." }
                            a(href = "/admin/events/create") { classes = setOf("inline-flex", "items-center", "gap-2", "px-6", "py-3", "bg-accent", "text-on-accent", "rounded-xl", "font-semibold"); +"+ Create Event" }
                        }
                    } else {
                        div {
                            classes = setOf("bg-card", "rounded-2xl", "border", "border-border", "overflow-hidden")
                            div {
                                classes = setOf("hidden", "md:block", "overflow-x-auto")
                                table {
                                    classes = setOf("w-full", "text-sm")
                                    thead {
                                        tr {
                                            classes = setOf("border-b", "border-border", "bg-muted/30")
                                            th { classes = setOf("text-left", "p-4", "font-semibold", "text-foreground"); +"Event" }
                                            th { classes = setOf("text-left", "p-4", "font-semibold", "text-foreground", "hidden", "lg:table-cell"); +"Date" }
                                            th { classes = setOf("text-left", "p-4", "font-semibold", "text-foreground", "hidden", "lg:table-cell"); +"Location" }
                                            th { classes = setOf("text-right", "p-4", "font-semibold", "text-foreground"); +"Price" }
                                            th { classes = setOf("text-right", "p-4", "font-semibold", "text-foreground", "hidden", "sm:table-cell"); +"Tickets" }
                                            th { classes = setOf("text-right", "p-4", "font-semibold", "text-foreground"); +"Actions" }
                                        }
                                    }
                                    tbody {
                                        events.forEach { event ->
                                            tr {
                                                classes = setOf("border-b", "border-border", "hover:bg-muted/20", "transition-colors")
                                                td { classes = setOf("p-4"); div { classes = setOf("font-semibold", "text-foreground"); +event.title } }
                                                td { classes = setOf("p-4", "text-muted-foreground", "hidden", "lg:table-cell"); +event.date }
                                                td { classes = setOf("p-4", "text-muted-foreground", "hidden", "lg:table-cell"); +event.location }
                                                td { classes = setOf("p-4", "text-right", "font-semibold", "text-foreground"); +"$${String.format("%.2f", event.ticketPrice)}" }
                                                td {
                                                    classes = setOf("p-4", "text-right", "hidden", "sm:table-cell")
                                                    span {
                                                        classes = setOf("inline-block", "px-2.5", "py-0.5", "rounded-full", "text-xs", "font-semibold",
                                                            if (event.availableTickets > 20) "bg-accent/10 text-accent"
                                                            else if (event.availableTickets > 0) "bg-yellow-100 text-yellow-800 dark:bg-yellow-900/30 dark:text-yellow-400"
                                                            else "bg-destructive/10 text-destructive")
                                                        +"${event.availableTickets}"
                                                    }
                                                }
                                                td {
                                                    classes = setOf("p-4", "text-right")
                                                    div {
                                                        classes = setOf("flex", "items-center", "justify-end", "gap-1")
                                                        a(href = "/admin/events/${event.id}/edit") {
                                                            classes = setOf("inline-flex", "items-center", "px-3", "py-1.5", "rounded-lg", "text-xs", "font-semibold", "bg-muted", "text-foreground", "hover:bg-accent/10", "hover:text-accent", "transition-colors")
                                                            +"Edit"
                                                        }
                                                        form(action = "/admin/events/${event.id}/delete", method = FormMethod.post) {
                                                            style = "display:inline;"
                                                            attributes["onsubmit"] = "return confirm('Delete this event? This cannot be undone.');"
                                                            button(type = ButtonType.submit) {
                                                                classes = setOf("inline-flex", "items-center", "px-3", "py-1.5", "rounded-lg", "text-xs", "font-semibold", "bg-destructive/10", "text-destructive", "hover:bg-destructive/20", "transition-colors")
                                                                +"Delete"
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            // Mobile cards
                            div {
                                classes = setOf("md:hidden", "divide-y", "divide-border")
                                events.forEach { event ->
                                    div {
                                        classes = setOf("p-4", "space-y-2")
                                        div {
                                            classes = setOf("flex", "items-start", "justify-between")
                                            div { p { classes = setOf("font-semibold", "text-foreground"); +event.title }; p { classes = setOf("text-xs", "text-muted-foreground"); +"${event.date} · ${event.location}" } }
                                            span { classes = setOf("font-bold", "text-foreground"); +"$${String.format("%.2f", event.ticketPrice)}" }
                                        }
                                        div {
                                            classes = setOf("flex", "items-center", "justify-between")
                                            span {
                                                classes = setOf("inline-block", "px-2", "py-0.5", "rounded-full", "text-xs", "font-semibold",
                                                    if (event.availableTickets > 20) "bg-accent/10 text-accent"
                                                    else if (event.availableTickets > 0) "bg-yellow-100 text-yellow-800 dark:bg-yellow-900/30 dark:text-yellow-400"
                                                    else "bg-destructive/10 text-destructive")
                                                +"${event.availableTickets} tickets"
                                            }
                                            div {
                                                classes = setOf("flex", "gap-2")
                                                a(href = "/admin/events/${event.id}/edit") { classes = setOf("px-3", "py-1.5", "rounded-lg", "text-xs", "font-semibold", "bg-muted", "text-foreground", "hover:bg-accent/10"); +"Edit" }
                                                form(action = "/admin/events/${event.id}/delete", method = FormMethod.post) {
                                                    style = "display:inline;"
                                                    attributes["onsubmit"] = "return confirm('Delete this event?');"
                                                    button(type = ButtonType.submit) { classes = setOf("px-3", "py-1.5", "rounded-lg", "text-xs", "font-semibold", "bg-destructive/10", "text-destructive"); +"Delete" }
                                                }
                                            }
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

    get("/admin/events/create") {
        val session = call.requireAdmin() ?: return@get
        call.respondText(
            baseLayout("Create Event", currentPath = "/admin/events/create", isAdmin = true) {
                renderEventForm("Create New Event", "Create Event", "/admin/events", null, emptyList())
            },
            ContentType.Text.Html
        )
    }

    post("/admin/events") {
        val session = call.requireAdmin() ?: return@post
        val (formEvent, errors) = parseEventForm(call)
        if (errors.isNotEmpty()) {
            call.respondText(
                baseLayout("Create Event", currentPath = "/admin/events/create", isAdmin = true) {
                    renderEventForm("Create New Event", "Create Event", "/admin/events", formEvent, errors)
                },
                ContentType.Text.Html
            )
            return@post
        }
        EventStore.addEvent(formEvent!!)
        call.respondRedirect("/admin/events")
    }

    get("/admin/events/{id}/edit") {
        val session = call.requireAdmin() ?: return@get
        val id = call.parameters["id"]?.toIntOrNull()
        val event = id?.let { EventStore.eventById(it) }
        if (event == null) {
            call.respondText(
                baseLayout("Not Found", isAdmin = true) {
                    div { classes = setOf("max-w-7xl", "mx-auto", "px-4", "py-20", "text-center"); h1 { classes = setOf("font-heading", "text-3xl", "font-bold", "mb-3"); +"Event not found" }; a(href = "/admin/events") { classes = setOf("inline-flex", "items-center", "gap-2", "px-6", "py-3", "bg-accent", "text-on-accent", "rounded-xl", "font-semibold"); +"← Back to Events" } }
                },
                ContentType.Text.Html
            )
            return@get
        }
        call.respondText(
            baseLayout("Edit — ${event.title}", currentPath = "/admin/events/${event.id}/edit", isAdmin = true) {
                renderEventForm("Edit Event", "Save Changes", "/admin/events/${event.id}/edit", event, emptyList())
            },
            ContentType.Text.Html
        )
    }

    post("/admin/events/{id}/edit") {
        val session = call.requireAdmin() ?: return@post
        val id = call.parameters["id"]?.toIntOrNull() ?: return@post
        val existing = EventStore.eventById(id) ?: run { call.respondRedirect("/admin/events"); return@post }
        val (formEvent, errors) = parseEventForm(call)
        if (errors.isNotEmpty()) {
            call.respondText(
                baseLayout("Edit Event", currentPath = "/admin/events/${id}/edit", isAdmin = true) {
                    renderEventForm("Edit Event", "Save Changes", "/admin/events/${id}/edit", formEvent ?: existing, errors)
                },
                ContentType.Text.Html
            )
            return@post
        }
        EventStore.updateEvent(id, formEvent!!)
        call.respondRedirect("/admin/events")
    }

    post("/admin/events/{id}/delete") {
        val session = call.requireAdmin() ?: return@post
        val id = call.parameters["id"]?.toIntOrNull() ?: return@post
        EventStore.deleteEvent(id)
        call.respondRedirect("/admin/events")
    }
}

data class EventFormResult(val event: Event?, val errors: List<String>)

suspend fun parseEventForm(call: ApplicationCall): EventFormResult {
    val params = call.receiveParameters()
    val title = params["title"]?.trim() ?: ""
    val date = params["date"]?.trim() ?: ""
    val location = params["location"]?.trim() ?: ""
    val description = params["description"]?.trim() ?: ""
    val imageUrl = params["imageUrl"]?.trim() ?: ""
    val priceStr = params["ticketPrice"]?.trim() ?: "0"
    val ticketsStr = params["availableTickets"]?.trim() ?: "0"

    val errors = mutableListOf<String>()
    if (title.isBlank()) errors.add("Title is required.")
    if (date.isBlank()) errors.add("Date is required.")
    if (location.isBlank()) errors.add("Location is required.")
    if (description.isBlank()) errors.add("Description is required.")
    val price = priceStr.toDoubleOrNull()
    if (price == null || price <= 0) errors.add("Ticket price must be a positive number.")
    val tickets = ticketsStr.toIntOrNull()
    if (tickets == null || tickets < 0) errors.add("Available tickets must be a non-negative integer.")

    val event = if (errors.isEmpty()) {
        Event(id = 0, title = title, date = date, location = location, description = description, imageUrl = imageUrl, ticketPrice = price!!, availableTickets = tickets!!)
    } else null

    return EventFormResult(event, errors)
}

fun DIV.renderEventForm(formTitle: String, submitLabel: String, actionUrl: String, event: Event?, errors: List<String>) {
    div {
        classes = setOf("max-w-2xl", "mx-auto", "px-4", "sm:px-6", "lg:px-8", "py-10", "sm:py-16")
        a(href = "/admin/events") {
            classes = setOf("inline-flex", "items-center", "gap-1.5", "text-sm", "text-muted-foreground", "hover:text-accent", "transition-colors", "mb-8")
            +"← Back to events"
        }
        h1 { classes = setOf("font-heading", "text-3xl", "sm:text-4xl", "font-bold", "text-foreground", "mb-8"); +formTitle }

        if (errors.isNotEmpty()) {
            div {
                classes = setOf("bg-destructive/10", "border", "border-destructive/30", "rounded-2xl", "p-5", "mb-6")
                p { classes = setOf("text-sm", "font-semibold", "text-destructive", "mb-2"); +"Please fix the following errors:" }
                errors.forEach { err -> p { classes = setOf("text-sm", "text-foreground", "mb-1"); +"• $err" } }
            }
        }

        form(action = actionUrl, method = FormMethod.post) {
            div {
                classes = setOf("mb-5")
                label { classes = setOf("block", "text-sm", "font-semibold", "text-foreground", "mb-2"); attributes["for"] = "title"; +"Event Title *" }
                input(type = InputType.text, name = "title") {
                    id = "title"
                    classes = setOf("w-full", "h-11", "px-4", "rounded-xl", "border", "border-border", "bg-card", "text-foreground", "focus:outline-none", "focus:ring-2", "focus:ring-accent")
                    value = event?.title ?: ""; required = true
                }
            }
            div {
                classes = setOf("mb-5")
                label { classes = setOf("block", "text-sm", "font-semibold", "text-foreground", "mb-2"); attributes["for"] = "date"; +"Date *" }
                input(type = InputType.text, name = "date") {
                    id = "date"
                    classes = setOf("w-full", "h-11", "px-4", "rounded-xl", "border", "border-border", "bg-card", "text-foreground", "focus:outline-none", "focus:ring-2", "focus:ring-accent")
                    placeholder = "e.g. 2026-08-15"; value = event?.date ?: ""; required = true
                }
                p { classes = setOf("text-xs", "text-muted-foreground", "mt-1"); +"Format: YYYY-MM-DD" }
            }
            div {
                classes = setOf("mb-5")
                label { classes = setOf("block", "text-sm", "font-semibold", "text-foreground", "mb-2"); attributes["for"] = "location"; +"Location *" }
                input(type = InputType.text, name = "location") {
                    id = "location"
                    classes = setOf("w-full", "h-11", "px-4", "rounded-xl", "border", "border-border", "bg-card", "text-foreground", "focus:outline-none", "focus:ring-2", "focus:ring-accent")
                    placeholder = "e.g. San Francisco, CA"; value = event?.location ?: ""; required = true
                }
            }
            div {
                classes = setOf("mb-5")
                label { classes = setOf("block", "text-sm", "font-semibold", "text-foreground", "mb-2"); attributes["for"] = "description"; +"Description *" }
                textArea(rows = "4") {
                    id = "description"
                    rows = "4"
                    classes = setOf("w-full", "px-4", "py-3", "rounded-xl", "border", "border-border", "bg-card", "text-foreground", "focus:outline-none", "focus:ring-2", "focus:ring-accent", "resize-y")
                    placeholder = "Describe the event..."
                    required = true
                    + (event?.description ?: "")
                }
            }
            div {
                classes = setOf("mb-5")
                label { classes = setOf("block", "text-sm", "font-semibold", "text-foreground", "mb-2"); attributes["for"] = "imageUrl"; +"Image URL" }
                input(type = InputType.url, name = "imageUrl") {
                    id = "imageUrl"
                    classes = setOf("w-full", "h-11", "px-4", "rounded-xl", "border", "border-border", "bg-card", "text-foreground", "focus:outline-none", "focus:ring-2", "focus:ring-accent")
                    placeholder = "https://example.com/image.jpg (optional)"; value = event?.imageUrl ?: ""
                }
            }
            div {
                classes = setOf("grid", "grid-cols-2", "gap-4", "mb-8")
                div {
                    label { classes = setOf("block", "text-sm", "font-semibold", "text-foreground", "mb-2"); attributes["for"] = "ticketPrice"; +"Price (\$) *" }
                    input(type = InputType.number, name = "ticketPrice") {
                        id = "ticketPrice"
                        classes = setOf("w-full", "h-11", "px-4", "rounded-xl", "border", "border-border", "bg-card", "text-foreground", "focus:outline-none", "focus:ring-2", "focus:ring-accent")
                        placeholder = "99.00"; value = event?.ticketPrice?.toString() ?: ""; min = "0.01"; step = "0.01"; required = true
                    }
                }
                div {
                    label { classes = setOf("block", "text-sm", "font-semibold", "text-foreground", "mb-2"); attributes["for"] = "availableTickets"; +"Tickets *" }
                    input(type = InputType.number, name = "availableTickets") {
                        id = "availableTickets"
                        classes = setOf("w-full", "h-11", "px-4", "rounded-xl", "border", "border-border", "bg-card", "text-foreground", "focus:outline-none", "focus:ring-2", "focus:ring-accent")
                        placeholder = "100"; value = event?.availableTickets?.toString() ?: ""; min = "0"; step = "1"; required = true
                    }
                }
            }
            div {
                classes = setOf("flex", "items-center", "gap-3")
                button(type = ButtonType.submit) {
                    classes = setOf("flex-1", "py-3.5", "bg-accent", "text-on-accent", "rounded-xl", "font-semibold", "transition-all", "hover:opacity-90", "active:scale-[0.98]", "shadow-lg", "shadow-accent/25")
                    +submitLabel
                }
                a(href = "/admin/events") {
                    classes = setOf("px-6", "py-3.5", "bg-muted", "text-foreground", "rounded-xl", "font-semibold", "hover:bg-muted/80", "transition-colors", "text-center")
                    +"Cancel"
                }
            }
        }
    }
}
