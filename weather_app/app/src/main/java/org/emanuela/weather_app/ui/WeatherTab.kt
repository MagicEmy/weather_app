package org.emanuela.weather_app.ui

import androidx.annotation.DrawableRes
import org.emanuela.weather_app.R

enum class WeatherTab(val label: String, @param:DrawableRes val iconRes: Int) {
    Currently("Currently", R.drawable.ic_currently),
    Today("Today", R.drawable.ic_today),
    Weekly("Weekly", R.drawable.ic_weekly),
}