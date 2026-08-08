package com.flux.routes

import com.flux.data.EventStore
import com.flux.template.baseLayout
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.html.*

fun Route.checkoutRoutes() {
    get("/events/{id}/checkout") {
        val eventId = call.parameters["id"]?.toIntOrNull()
        val event = eventId?.let { EventStore.eventById(it) }

        if (event == null) {
            call.respondText(
                baseLayout("Not Found") {
                    div {
                        classes = setOf("max-w-7xl", "mx-auto", "px-4", "sm:px-6", "lg:px-8", "py-20", "text-center")
                        h1 { classes = setOf("font-heading", "text-3xl", "font-bold", "text-foreground", "mb-3"); +"Event not found" }
                        a(href = "/") { classes = setOf("inline-flex", "items-center", "gap-2", "px-6", "py-3", "bg-accent", "text-on-accent", "rounded-xl", "font-semibold"); +"← Back to Events" }
                    }
                },
                ContentType.Text.Html
            )
            return@get
        }

        if (event.availableTickets <= 0) {
            call.respondText(
                baseLayout("Sold Out — ${event.title}") {
                    div {
                        classes = setOf("max-w-2xl", "mx-auto", "px-4", "sm:px-6", "lg:px-8", "py-20", "text-center")
                        div { classes = setOf("text-6xl", "mb-6"); +"🎟️" }
                        h1 { classes = setOf("font-heading", "text-3xl", "font-bold", "text-foreground", "mb-3"); +"Sold Out" }
                        p { classes = setOf("text-muted-foreground", "mb-8"); +"Sorry, tickets for \"${event.title}\" are no longer available." }
                        a(href = "/events/${event.id}") { classes = setOf("inline-flex", "items-center", "gap-2", "px-6", "py-3", "bg-accent", "text-on-accent", "rounded-xl", "font-semibold"); +"← Back to Event" }
                    }
                },
                ContentType.Text.Html
            )
            return@get
        }

        call.respondText(
            baseLayout("Checkout — ${event.title}") {
                div {
                    classes = setOf("max-w-2xl", "mx-auto", "px-4", "sm:px-6", "lg:px-8", "py-10", "sm:py-16")
                    a(href = "/events/${event.id}") { classes = setOf("inline-flex", "items-center", "gap-1.5", "text-sm", "text-muted-foreground", "hover:text-accent", "transition-colors", "mb-8"); +"← Back to event" }
                    h1 { classes = setOf("font-heading", "text-3xl", "sm:text-4xl", "font-bold", "text-foreground", "mb-2"); +"Checkout" }
                    p {
                        classes = setOf("text-muted-foreground", "mb-8")
                        +"You're purchasing tickets for "; strong { classes = setOf("text-foreground"); +event.title }
                    }
                    div {
                        classes = setOf("bg-muted/30", "rounded-2xl", "p-5", "mb-8", "border", "border-border")
                        div { classes = setOf("flex", "items-center", "justify-between", "mb-2"); span { classes = setOf("text-sm", "text-muted-foreground"); +"Event" }; span { classes = setOf("text-sm", "font-semibold", "text-foreground"); +event.title } }
                        div { classes = setOf("flex", "items-center", "justify-between", "mb-2"); span { classes = setOf("text-sm", "text-muted-foreground"); +"Date" }; span { classes = setOf("text-sm", "font-semibold", "text-foreground"); +event.date } }
                        div { classes = setOf("flex", "items-center", "justify-between"); span { classes = setOf("text-sm", "text-muted-foreground"); +"Price per ticket" }; span { classes = setOf("text-sm", "font-semibold", "text-foreground"); +"$${String.format("%.2f", event.ticketPrice)}" } }
                    }
                    form(action = "/events/${event.id}/checkout", method = FormMethod.post) {
                        div {
                            classes = setOf("mb-6")
                            label { classes = setOf("block", "text-sm", "font-semibold", "text-foreground", "mb-2"); attributes["for"] = "quantity"; +"Number of Tickets" }
                            div {
                                classes = setOf("flex", "items-center", "gap-3")
                                button {
                                    type = ButtonType.button
                                    classes = setOf("w-11", "h-11", "flex", "items-center", "justify-center", "rounded-xl", "border", "border-border", "bg-card", "text-foreground", "text-xl", "font-bold", "transition-all", "hover:bg-muted", "active:scale-90", "disabled:opacity-40", "disabled:cursor-not-allowed")
                                    attributes["aria-label"] = "Decrease quantity"
                                    onClick = "var q=document.getElementById('quantity');var v=parseInt(q.value);if(v>1)q.value=v-1;updateTotal();return false;"
                                    +"−"
                                }
                                input(type = InputType.number, name = "quantity") {
                                    id = "quantity"
                                    classes = setOf("w-20", "h-11", "text-center", "text-lg", "font-bold", "rounded-xl", "border", "border-border", "bg-card", "text-foreground", "focus:outline-none", "focus:ring-2", "focus:ring-accent", "focus:border-accent")
                                    value = "1"; min = "1"; max = event.availableTickets.toString()
                                    attributes["onchange"] = "updateTotal()"
                                    attributes["oninput"] = "updateTotal()"
                                    attributes["aria-label"] = "Ticket quantity"
                                }
                                button {
                                    type = ButtonType.button
                                    classes = setOf("w-11", "h-11", "flex", "items-center", "justify-center", "rounded-xl", "border", "border-border", "bg-card", "text-foreground", "text-xl", "font-bold", "transition-all", "hover:bg-muted", "active:scale-90", "disabled:opacity-40", "disabled:cursor-not-allowed")
                                    attributes["aria-label"] = "Increase quantity"
                                    onClick = "var q=document.getElementById('quantity');var v=parseInt(q.value);var max=${event.availableTickets};if(v<max)q.value=v+1;updateTotal();return false;"
                                    +"+"
                                }
                            }
                            p { id = "quantity-hint"; classes = setOf("text-xs", "text-muted-foreground", "mt-2"); +"${event.availableTickets} tickets available" }
                        }
                        div {
                            classes = setOf("mb-6")
                            label { classes = setOf("block", "text-sm", "font-semibold", "text-foreground", "mb-2"); attributes["for"] = "email"; +"Email Address" }
                            input(type = InputType.email, name = "email") {
                                id = "email"
                                classes = setOf("w-full", "h-11", "px-4", "rounded-xl", "border", "border-border", "bg-card", "text-foreground", "text-base", "focus:outline-none", "focus:ring-2", "focus:ring-accent", "focus:border-accent", "placeholder:text-muted-foreground/60")
                                placeholder = "you@example.com"; required = true
                                attributes["aria-label"] = "Email address"
                            }
                        }
                        div {
                            classes = setOf("bg-muted/30", "rounded-2xl", "p-5", "mb-8", "border", "border-border")
                            div { classes = setOf("flex", "items-center", "justify-between"); span { classes = setOf("text-sm", "font-semibold", "text-foreground"); +"Total" }; span { id = "total-display"; classes = setOf("text-2xl", "font-bold", "text-accent", "font-heading"); +"$${String.format("%.2f", event.ticketPrice)}" } }
                        }
                        button(type = ButtonType.submit) {
                            id = "submit-btn"
                            classes = setOf("w-full", "py-4", "px-8", "bg-accent", "text-on-accent", "rounded-xl", "font-semibold", "text-lg", "transition-all", "hover:opacity-90", "active:scale-[0.98]", "shadow-lg", "shadow-accent/25", "disabled:opacity-50", "disabled:cursor-not-allowed")
                            +"Place Order"
                        }
                    }
                    script {
                        unsafe {
                            raw("""
function updateTotal(){var q=parseInt(document.getElementById('quantity').value)||1;var p=${event.ticketPrice};var t=(q*p).toFixed(2);document.getElementById('total-display').textContent='$'+t;}
document.getElementById('quantity').addEventListener('input',updateTotal);
""".trimIndent())
                        }
                    }
                }
            },
            ContentType.Text.Html
        )
    }

    post("/events/{id}/checkout") {
        val eventId = call.parameters["id"]?.toIntOrNull()
        val event = eventId?.let { EventStore.eventById(it) }

        if (event == null) {
            call.respondText(
                baseLayout("Not Found") {
                    div { classes = setOf("max-w-7xl", "mx-auto", "px-4", "py-20", "text-center"); h1 { classes = setOf("font-heading", "text-3xl", "font-bold"); +"Event not found" } }
                },
                ContentType.Text.Html
            )
            return@post
        }

        val formParams = call.receiveParameters()
        val quantityStr = formParams["quantity"] ?: "1"
        val email = formParams["email"]?.trim() ?: ""
        val quantity = quantityStr.toIntOrNull() ?: 1

        val errors = mutableListOf<String>()
        if (email.isBlank() || !email.contains("@") || !email.contains(".")) {
            errors.add("Please enter a valid email address.")
        }
        if (quantity < 1) {
            errors.add("Quantity must be at least 1.")
        }
        if (quantity > event.availableTickets) {
            errors.add("Only ${event.availableTickets} tickets available.")
        }

        if (errors.isNotEmpty()) {
            call.respondText(
                baseLayout("Checkout Error — ${event.title}") {
                    div {
                        classes = setOf("max-w-2xl", "mx-auto", "px-4", "sm:px-6", "lg:px-8", "py-20")
                        div {
                            classes = setOf("bg-destructive/10", "border", "border-destructive/30", "rounded-2xl", "p-6", "mb-8")
                            h2 { classes = setOf("font-heading", "text-lg", "font-bold", "text-destructive", "mb-3"); +"Checkout Error" }
                            errors.forEach { err -> p { classes = setOf("text-sm", "text-foreground", "mb-1"); +"• $err" } }
                        }
                        a(href = "/events/${event.id}/checkout") { classes = setOf("inline-flex", "items-center", "gap-2", "px-6", "py-3", "bg-accent", "text-on-accent", "rounded-xl", "font-semibold"); +"← Try Again" }
                    }
                },
                ContentType.Text.Html
            )
            return@post
        }

        val totalPrice = quantity * event.ticketPrice
        val order = EventStore.createOrder(event.id, quantity, email, totalPrice)

        if (order == null) {
            call.respondText(
                baseLayout("Checkout Error — ${event.title}") {
                    div {
                        classes = setOf("max-w-2xl", "mx-auto", "px-4", "py-20", "text-center")
                        h2 { classes = setOf("font-heading", "text-xl", "font-bold", "text-destructive", "mb-4"); +"Unable to complete order" }
                        p { classes = setOf("text-muted-foreground", "mb-6"); +"Tickets may have sold out while you were checking out." }
                        a(href = "/events/${event.id}/checkout") { classes = setOf("inline-flex", "items-center", "gap-2", "px-6", "py-3", "bg-accent", "text-on-accent", "rounded-xl", "font-semibold"); +"← Try Again" }
                    }
                },
                ContentType.Text.Html
            )
            return@post
        }

        call.respondText(
            baseLayout("Processing — ${event.title}") {
                div {
                    classes = setOf("max-w-xl", "mx-auto", "px-4", "sm:px-6", "lg:px-8", "py-20", "text-center")
                    div {
                        classes = setOf("mb-8")
                        div { classes = setOf("inline-block", "w-16", "h-16", "rounded-full", "border-4", "border-muted", "border-t-accent"); style = "animation: spin 0.8s linear infinite;" }
                    }
                    h1 { classes = setOf("font-heading", "text-2xl", "font-bold", "text-foreground", "mb-3"); +"Processing Payment" }
                    p { classes = setOf("text-muted-foreground", "mb-2"); +"Mock payment gateway — test card: 4242 4242 4242 4242" }
                    p { id = "redirect-hint"; classes = setOf("text-sm", "text-muted-foreground"); +"Redirecting to confirmation..." }
                }
                script {
                    unsafe {
                        raw("setTimeout(function(){window.location.href='/events/${event.id}/confirmation?orderId=${order.id}';},2000);")
                    }
                }
            },
            ContentType.Text.Html
        )
    }

    get("/events/{id}/confirmation") {
        val eventId = call.parameters["id"]?.toIntOrNull()
        val orderId = call.request.queryParameters["orderId"]?.toIntOrNull()
        val event = eventId?.let { EventStore.eventById(it) }
        val order = orderId?.let { EventStore.orderById(it) }

        if (event == null || order == null || order.eventId != eventId) {
            call.respondText(
                baseLayout("Not Found") {
                    div { classes = setOf("max-w-7xl", "mx-auto", "px-4", "py-20", "text-center"); h1 { classes = setOf("font-heading", "text-3xl", "font-bold"); +"Order not found" }; a(href = "/") { classes = setOf("inline-flex", "items-center", "gap-2", "px-6", "py-3", "bg-accent", "text-on-accent", "rounded-xl", "font-semibold"); +"← Back to Events" } }
                },
                ContentType.Text.Html
            )
            return@get
        }

        call.respondText(
            baseLayout("Order Confirmed — ${event.title}") {
                div {
                    classes = setOf("max-w-2xl", "mx-auto", "px-4", "sm:px-6", "lg:px-8", "py-10", "sm:py-16")
                    div {
                        classes = setOf("text-center", "mb-10")
                        div { classes = setOf("inline-flex", "items-center", "justify-center", "w-20", "h-20", "rounded-full", "bg-accent/10", "mb-6"); span { classes = setOf("text-4xl"); +"✓" } }
                        div { classes = setOf("inline-block", "-rotate-3", "border-2", "border-accent", "bg-card", "px-4", "py-1.5", "rounded-lg", "mb-4"); span { classes = setOf("text-sm", "font-semibold", "text-accent", "font-heading"); +"Order #${order.id}" } }
                        h1 { classes = setOf("font-heading", "text-3xl", "sm:text-4xl", "font-bold", "text-foreground", "mb-3"); +"Order Confirmed!" }
                        p { classes = setOf("text-muted-foreground"); +"A confirmation has been sent to "; strong { classes = setOf("text-foreground"); +order.customerEmail } }
                    }
                    div {
                        classes = setOf("bg-card", "rounded-2xl", "border", "border-border", "overflow-hidden", "mb-8")
                        div { classes = setOf("px-6", "py-4", "border-b", "border-border", "bg-muted/30"); h2 { classes = setOf("font-heading", "font-bold", "text-foreground"); +"Order Summary" } }
                        div {
                            classes = setOf("p-6", "space-y-4")
                            div { classes = setOf("flex", "justify-between", "items-start"); div { p { classes = setOf("text-sm", "text-muted-foreground", "mb-0.5"); +"Event" }; p { classes = setOf("font-semibold", "text-foreground"); +event.title } } }
                            div { classes = setOf("flex", "justify-between"); span { classes = setOf("text-sm", "text-muted-foreground"); +"Date" }; span { classes = setOf("text-sm", "font-semibold", "text-foreground"); +event.date } }
                            div { classes = setOf("flex", "justify-between"); span { classes = setOf("text-sm", "text-muted-foreground"); +"Location" }; span { classes = setOf("text-sm", "font-semibold", "text-foreground"); +event.location } }
                            div { classes = setOf("flex", "justify-between"); span { classes = setOf("text-sm", "text-muted-foreground"); +"Quantity" }; span { classes = setOf("text-sm", "font-semibold", "text-foreground"); +"${order.quantity} × $${String.format("%.2f", event.ticketPrice)}" } }
                            div { classes = setOf("flex", "justify-between", "pt-4", "border-t", "border-border"); span { classes = setOf("font-semibold", "text-foreground"); +"Total Charged" }; span { classes = setOf("text-xl", "font-bold", "text-accent", "font-heading"); +"$${String.format("%.2f", order.totalPrice)}" } }
                            div { classes = setOf("flex", "justify-between"); span { classes = setOf("text-sm", "text-muted-foreground"); +"Status" }; span { classes = setOf("inline-flex", "items-center", "px-2.5", "py-0.5", "rounded-full", "text-xs", "font-semibold", "bg-accent/10", "text-accent"); +order.status.uppercase() } }
                        }
                    }
                    div { classes = setOf("text-center"); a(href = "/") { classes = setOf("inline-flex", "items-center", "gap-2", "px-8", "py-4", "bg-accent", "text-on-accent", "rounded-xl", "font-semibold", "text-lg", "transition-all", "hover:opacity-90", "active:scale-95"); +"← Browse More Events" } }
                }
            },
            ContentType.Text.Html
        )
    }
}
