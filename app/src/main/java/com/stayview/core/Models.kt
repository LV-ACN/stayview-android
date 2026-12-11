package com.stayview.core

data class Room(
    val id: String,
    val slug: String,
    val name: String,
    val shortDescription: String = "",
    val pricePerNight: Int,
    val currency: String = "INR",
    val amenities: List<String> = emptyList(),
    val maxGuests: Int = 2,
    val bedType: String = "king",
    val category: String,
    val rating: Double = 0.0,
    val available: Boolean = true,
    val loyaltyDiscount: Boolean = false,
)

object SampleRooms {
    val all: List<Room> = listOf(
        Room("r1", "harbor-king", "Harbor King", "A quiet king room over the harbor.", 8500, "INR",
            listOf("wifi", "breakfast", "sea view", "minibar"), 2, "king", "deluxe", 4.6, true, true),
        Room("r2", "garden-twin", "Garden Twin", "Two beds facing the garden.", 6200, "INR",
            listOf("wifi", "garden view"), 2, "twin", "standard", 4.3, true, false),
        Room("r3", "skyline-suite", "Skyline Suite", "Corner suite with city views.", 18000, "INR",
            listOf("wifi", "lounge", "butler", "city view"), 4, "king", "suite", 4.9, false, true),
        Room("r4", "family-queen", "Family Queen", "Room for the whole family.", 9800, "INR",
            listOf("wifi", "sofa bed", "breakfast"), 4, "queen", "family", 4.4, true, false),
    )
}
