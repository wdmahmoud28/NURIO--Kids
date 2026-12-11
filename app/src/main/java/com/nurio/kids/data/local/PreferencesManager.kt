package com.nurio.kids.data.local

import android.content.Context
import com.nurio.kids.data.models.KidProfile

class PreferencesManager(context: Context) {

    private val preferences = context.getSharedPreferences(
        "nurio_kids_data",
        Context.MODE_PRIVATE
    )

    fun saveProfile(profile: KidProfile) {
        preferences.edit()
            .putString("kid_name", profile.name)
            .putInt("kid_age", profile.age)
            .putString("kid_avatar", profile.avatar)
            .putInt("screen_time", profile.dailyScreenTimeMinutes)
            .putInt("completed_lessons", profile.completedLessons)
            .putInt("stars", profile.stars)
            .apply()
    }

    fun getProfile(): KidProfile {
        return KidProfile(
            name = preferences.getString("kid_name", "صديقي") ?: "صديقي",
            age = preferences.getInt("kid_age", 8),
            avatar = preferences.getString("kid_avatar", "🧒") ?: "🧒",
            dailyScreenTimeMinutes = preferences.getInt("screen_time", 120),
            completedLessons = preferences.getInt("completed_lessons", 0),
            stars = preferences.getInt("stars", 0)
        )
    }
}
