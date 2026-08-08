package com.flux.data

import com.flux.model.Event
import com.flux.model.Order
import java.util.Collections
import java.util.concurrent.atomic.AtomicInteger

object EventStore {
    private val events = Collections.synchronizedList(mutableListOf<Event>())
    private val orders = Collections.synchronizedList(mutableListOf<Order>())
    private val eventIdSeq = AtomicInteger(0)
    private val orderIdSeq = AtomicInteger(0)
    private var seeded = false

    fun allEvents(): List<Event> = events.toList()

    fun upcomingEvents(): List<Event> = events.filter { it.availableTickets > 0 }

    fun eventById(id: Int): Event? = events.find { it.id == id }

    fun addEvent(event: Event): Event {
        val newId = eventIdSeq.incrementAndGet()
        val created = event.copy(id = newId)
        events.add(created)
        return created
    }

    fun updateEvent(id: Int, updated: Event): Boolean {
        val idx = events.indexOfFirst { it.id == id }
        if (idx == -1) return false
        events[idx] = updated.copy(id = id)
        return true
    }

    fun deleteEvent(id: Int): Boolean {
        return events.removeIf { it.id == id }
    }

    fun createOrder(eventId: Int, quantity: Int, email: String, totalPrice: Double): Order? {
        val idx = events.indexOfFirst { it.id == eventId }
        if (idx == -1) return null
        val event = events[idx]
        if (event.availableTickets < quantity) return null

        // Atomic decrement
        events[idx] = event.copy(availableTickets = event.availableTickets - quantity)

        val order = Order(
            id = orderIdSeq.incrementAndGet(),
            eventId = eventId,
            quantity = quantity,
            customerEmail = email,
            status = "confirmed",
            totalPrice = totalPrice
        )
        orders.add(order)
        return order
    }

    fun orderById(id: Int): Order? = orders.find { it.id == id }

    fun seedIfEmpty() {
        if (seeded) return
        seeded = true

        val demoEvents = listOf(
            Event(
                id = eventIdSeq.incrementAndGet(),
                title = "KotlinConf Global Summit",
                date = "2026-07-15",
                location = "Copenhagen, Denmark",
                description = "The premier Kotlin conference returns with three days of talks, workshops, and community connections. Featuring core language designers, library authors, and practitioners from across the ecosystem. Whether you're building server-side applications, Android apps, or multiplatform projects, KotlinConf has sessions tailored for you.",
                imageUrl = "",
                ticketPrice = 299.00,
                availableTickets = 42
            ),
            Event(
                id = eventIdSeq.incrementAndGet(),
                title = "React Miami 2026",
                date = "2026-08-03",
                location = "Miami, FL, USA",
                description = "Two full days of React, React Native, and the wider frontend ecosystem — right on the beach. Workshops cover Next.js App Router patterns, server components in production, and state management at scale. The talk track spans design systems, accessibility engineering, and performance deep-dives.",
                imageUrl = "",
                ticketPrice = 249.00,
                availableTickets = 128
            ),
            Event(
                id = eventIdSeq.incrementAndGet(),
                title = "RustFest Barcelona",
                date = "2026-09-12",
                location = "Barcelona, Spain",
                description = "Europe's community-driven Rust conference returns to Barcelona. A single track of carefully curated talks covers systems programming, embedded Rust, async runtime internals, and WebAssembly. The unconference day lets you shape the agenda. Expect excellent coffee and late-night hack sessions.",
                imageUrl = "",
                ticketPrice = 180.00,
                availableTickets = 3
            ),
            Event(
                id = eventIdSeq.incrementAndGet(),
                title = "PyCon Africa 2026",
                date = "2026-06-20",
                location = "Nairobi, Kenya",
                description = "The largest Python gathering on the continent, bringing together developers, data scientists, educators, and open-source maintainers. Tutorials span machine learning with JAX, high-performance web APIs, and geospatial data pipelines. The sprints day contributes directly to CPython and key ecosystem projects.",
                imageUrl = "",
                ticketPrice = 95.00,
                availableTickets = 200
            ),
            Event(
                id = eventIdSeq.incrementAndGet(),
                title = "Design Systems Week",
                date = "2026-10-05",
                location = "London, UK",
                description = "A week-long deep dive into design systems at scale. Morning keynotes from leaders at GOV.UK, Shopify, and Atlassian. Afternoon workshops on token architecture, Figma-to-code pipelines, and accessibility automation. The final day is an open jam where teams redesign real public-service interfaces together.",
                imageUrl = "",
                ticketPrice = 450.00,
                availableTickets = 56
            )
        )
        events.addAll(demoEvents)
        println("Seeded ${demoEvents.size} demo events")
    }

    // Admin credentials (username -> password)
    private val adminCredentials = mapOf(
        "cenius" to "cenius",
        "admin" to "admin123"
    )

    fun validateAdmin(username: String, password: String): Boolean {
        return adminCredentials[username] == password
    }
}
