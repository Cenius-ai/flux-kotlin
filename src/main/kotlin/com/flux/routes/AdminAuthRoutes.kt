package com.flux.routes

import com.flux.data.EventStore
import com.flux.template.baseLayout
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.sessions.*
import kotlinx.html.*

data class AdminSession(val username: String)

fun Route.adminAuthRoutes() {
    get("/admin/login") {
        call.respondText(
            baseLayout("Admin Login", currentPath = "/admin/login") {
                div {
                    classes = setOf("min-h-[80vh]", "flex", "items-center", "justify-center", "px-4")
                    div {
                        classes = setOf("w-full", "max-w-sm")
                        div {
                            classes = setOf("text-center", "mb-8")
                            div { classes = setOf("inline-flex", "items-center", "justify-center", "w-16", "h-16", "rounded-2xl", "bg-accent/10", "mb-4"); span { classes = setOf("text-3xl"); +"🔐" } }
                            h1 { classes = setOf("font-heading", "text-2xl", "font-bold", "text-foreground", "mb-2"); +"Admin Login" }
                            p { classes = setOf("text-sm", "text-muted-foreground"); +"Sign in to manage events" }
                        }
                        div {
                            classes = setOf("bg-muted/50", "border", "border-border", "rounded-xl", "p-4", "mb-6")
                            p { classes = setOf("text-xs", "font-semibold", "text-muted-foreground", "uppercase", "tracking-wider", "mb-2"); +"Demo Credentials" }
                            p { classes = setOf("text-sm", "text-foreground"); +"Username: "; strong { +"cenius" }; +" / Password: "; strong { +"cenius" } }
                            p { classes = setOf("text-sm", "text-foreground"); +"Username: "; strong { +"admin" }; +" / Password: "; strong { +"admin123" } }
                        }
                        form(action = "/admin/login", method = FormMethod.post) {
                            div {
                                classes = setOf("mb-4")
                                label { classes = setOf("block", "text-sm", "font-semibold", "text-foreground", "mb-2"); attributes["for"] = "username"; +"Username" }
                                input(type = InputType.text, name = "username") {
                                    id = "username"
                                    classes = setOf("w-full", "h-11", "px-4", "rounded-xl", "border", "border-border", "bg-card", "text-foreground", "text-base", "focus:outline-none", "focus:ring-2", "focus:ring-accent", "focus:border-accent", "placeholder:text-muted-foreground/60")
                                    placeholder = "Enter username"; required = true
                                    attributes["autocomplete"] = "username"; attributes["aria-label"] = "Username"
                                }
                            }
                            div {
                                classes = setOf("mb-6")
                                label { classes = setOf("block", "text-sm", "font-semibold", "text-foreground", "mb-2"); attributes["for"] = "password"; +"Password" }
                                input(type = InputType.password, name = "password") {
                                    id = "password"
                                    classes = setOf("w-full", "h-11", "px-4", "rounded-xl", "border", "border-border", "bg-card", "text-foreground", "text-base", "focus:outline-none", "focus:ring-2", "focus:ring-accent", "focus:border-accent", "placeholder:text-muted-foreground/60")
                                    placeholder = "Enter password"; required = true
                                    attributes["autocomplete"] = "current-password"; attributes["aria-label"] = "Password"
                                }
                            }
                            button(type = ButtonType.submit) {
                                classes = setOf("w-full", "py-3.5", "px-6", "bg-accent", "text-on-accent", "rounded-xl", "font-semibold", "text-base", "transition-all", "hover:opacity-90", "active:scale-[0.98]", "shadow-lg", "shadow-accent/25")
                                +"Sign In"
                            }
                        }
                    }
                }
            },
            ContentType.Text.Html
        )
    }

    post("/admin/login") {
        val formParams = call.receiveParameters()
        val username = formParams["username"]?.trim() ?: ""
        val password = formParams["password"]?.trim() ?: ""

        if (EventStore.validateAdmin(username, password)) {
            call.sessions.set(AdminSession(username))
            call.respondRedirect("/admin/events")
        } else {
            call.respondText(
                baseLayout("Admin Login", currentPath = "/admin/login") {
                    div {
                        classes = setOf("min-h-[80vh]", "flex", "items-center", "justify-center", "px-4")
                        div {
                            classes = setOf("w-full", "max-w-sm")
                            div {
                                classes = setOf("text-center", "mb-8")
                                div { classes = setOf("inline-flex", "items-center", "justify-center", "w-16", "h-16", "rounded-2xl", "bg-accent/10", "mb-4"); span { classes = setOf("text-3xl"); +"🔐" } }
                                h1 { classes = setOf("font-heading", "text-2xl", "font-bold", "text-foreground", "mb-2"); +"Admin Login" }
                            }
                            div {
                                classes = setOf("bg-destructive/10", "border", "border-destructive/30", "rounded-xl", "p-4", "mb-6")
                                p { classes = setOf("text-sm", "text-destructive", "font-medium"); +"Invalid username or password. Please try again." }
                            }
                            div {
                                classes = setOf("bg-muted/50", "border", "border-border", "rounded-xl", "p-4", "mb-6")
                                p { classes = setOf("text-xs", "font-semibold", "text-muted-foreground", "uppercase", "tracking-wider", "mb-2"); +"Demo Credentials" }
                                p { classes = setOf("text-sm", "text-foreground"); +"Username: "; strong { +"cenius" }; +" / Password: "; strong { +"cenius" } }
                                p { classes = setOf("text-sm", "text-foreground"); +"Username: "; strong { +"admin" }; +" / Password: "; strong { +"admin123" } }
                            }
                            form(action = "/admin/login", method = FormMethod.post) {
                                div {
                                    classes = setOf("mb-4")
                                    label { classes = setOf("block", "text-sm", "font-semibold", "text-foreground", "mb-2"); attributes["for"] = "username"; +"Username" }
                                    input(type = InputType.text, name = "username") {
                                        id = "username"
                                        classes = setOf("w-full", "h-11", "px-4", "rounded-xl", "border", "border-border", "bg-card", "text-foreground", "text-base", "focus:outline-none", "focus:ring-2", "focus:ring-accent", "focus:border-accent")
                                        value = username; required = true
                                        attributes["autocomplete"] = "username"; attributes["aria-label"] = "Username"
                                    }
                                }
                                div {
                                    classes = setOf("mb-6")
                                    label { classes = setOf("block", "text-sm", "font-semibold", "text-foreground", "mb-2"); attributes["for"] = "password"; +"Password" }
                                    input(type = InputType.password, name = "password") {
                                        id = "password"
                                        classes = setOf("w-full", "h-11", "px-4", "rounded-xl", "border", "border-border", "bg-card", "text-foreground", "text-base", "focus:outline-none", "focus:ring-2", "focus:ring-accent", "focus:border-accent")
                                        required = true
                                        attributes["autocomplete"] = "current-password"; attributes["aria-label"] = "Password"
                                    }
                                }
                                button(type = ButtonType.submit) {
                                    classes = setOf("w-full", "py-3.5", "px-6", "bg-accent", "text-on-accent", "rounded-xl", "font-semibold", "text-base", "transition-all", "hover:opacity-90", "active:scale-[0.98]", "shadow-lg", "shadow-accent/25")
                                    +"Sign In"
                                }
                            }
                        }
                    }
                },
                ContentType.Text.Html
            )
        }
    }

    get("/logout") {
        call.sessions.clear<AdminSession>()
        call.respondRedirect("/admin/login")
    }
}
