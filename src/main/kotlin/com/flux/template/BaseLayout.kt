package com.flux.template

import kotlinx.html.*
import kotlinx.html.stream.createHTML

fun baseLayout(
    title: String,
    currentPath: String = "/",
    isAdmin: Boolean = false,
    pageContent: DIV.() -> Unit
): String = createHTML().html {
    head {
        meta(charset = "utf-8")
        meta(name = "viewport", content = "width=device-width, initial-scale=1")
        meta(name = "description", content = "Flux — Conference event management and ticketing")
        title { +"$title — Flux" }
        link(rel = "stylesheet", href = "/static/css/output.css")
        link(rel = "stylesheet", href = "/static/css/fonts.css")
        link(rel = "icon", href = "/static/favicon.svg", type = "image/svg+xml")
        script {
            unsafe {
                raw("""
(function(){var t=localStorage.getItem('flux-theme');if(t==='dark'||(!t&&window.matchMedia('(prefers-color-scheme:dark)').matches)){document.documentElement.classList.add('dark');}})();
""".trimIndent())
            }
        }
    }
    body {
        classes = setOf("bg-background", "text-foreground", "min-h-screen", "flex", "flex-col", "font-body", "antialiased")

        header {
            classes = setOf("sticky", "top-0", "z-50", "bg-background/80", "backdrop-blur-md", "border-b", "border-border", "transition-shadow")
            nav {
                classes = setOf("max-w-7xl", "mx-auto", "px-4", "sm:px-6", "lg:px-8", "flex", "items-center", "justify-between", "h-16")
                a(href = "/") {
                    classes = setOf("flex", "items-center", "gap-2", "no-underline")
                    span {
                        classes = setOf("font-heading", "text-2xl", "font-bold", "text-accent", "tracking-tight")
                        +"◆ Flux"
                    }
                }
                div {
                    classes = setOf("flex", "items-center", "gap-1", "sm:gap-2")
                    a(href = "/") {
                        classes = setOf("px-3", "py-2", "rounded-lg", "text-sm", "font-medium", "transition-colors", "hover:bg-muted", if (currentPath == "/") "bg-muted text-accent" else "text-muted-foreground")
                        +"Events"
                    }
                    if (isAdmin) {
                        a(href = "/admin/events") {
                            classes = setOf("px-3", "py-2", "rounded-lg", "text-sm", "font-medium", "transition-colors", "hover:bg-muted", if (currentPath.startsWith("/admin")) "bg-muted text-accent" else "text-muted-foreground")
                            +"Admin"
                        }
                        a(href = "/logout") {
                            classes = setOf("px-3", "py-2", "rounded-lg", "text-sm", "font-medium", "text-muted-foreground", "transition-colors", "hover:bg-muted")
                            +"Logout"
                        }
                    } else {
                        a(href = "/admin/login") {
                            classes = setOf("px-3", "py-2", "rounded-lg", "text-sm", "font-medium", "text-muted-foreground", "transition-colors", "hover:bg-muted")
                            +"Admin"
                        }
                    }
                    button {
                        id = "theme-toggle"
                        classes = setOf("ml-1", "p-2", "rounded-lg", "text-muted-foreground", "hover:bg-muted", "transition-colors", "focus-visible:ring-2", "focus-visible:ring-ring")
                        attributes["aria-label"] = "Toggle dark mode"
                        attributes["onclick"] = "window.toggleTheme()"
                        span { classes = setOf("block", "dark:hidden"); unsafe { raw("&#9790;") } }
                        span { classes = setOf("hidden", "dark:block"); unsafe { raw("&#9791;") } }
                    }
                }
            }
        }

        div {
            classes = setOf("flex-1")
            pageContent()
        }

        footer {
            classes = setOf("border-t", "border-border", "bg-muted/50", "mt-auto")
            div {
                classes = setOf("max-w-7xl", "mx-auto", "px-4", "sm:px-6", "lg:px-8", "py-8", "flex", "flex-col", "sm:flex-row", "items-center", "justify-between", "gap-4")
                p {
                    classes = setOf("text-sm", "text-muted-foreground")
                    +"© 2026 Flux Conference Ticketing. Built for demo purposes."
                }
                div {
                    classes = setOf("flex", "gap-4")
                    a(href = "/") { classes = setOf("text-sm", "text-muted-foreground", "hover:text-accent", "transition-colors"); +"Events" }
                    a(href = "/admin/login") { classes = setOf("text-sm", "text-muted-foreground", "hover:text-accent", "transition-colors"); +"Admin" }
                }
            }
        }

        script { src = "/static/js/dark-mode.js" }
    }
}
