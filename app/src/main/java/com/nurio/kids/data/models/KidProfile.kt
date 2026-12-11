package com.nurio.kids.data.models

data class KidProfile(
    val name: String = "صديقي",
    val age: Int = 8,
    val avatar: String = "🧒",
    val dailyScreenTimeMinutes: Int = 120,
    val completedLessons: Int = 0,
    val stars: Int = 0
)
