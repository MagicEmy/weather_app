package org.emanuela.weather_app.ui

import androidx.compose.runtime.saveable.Saver

sealed interface LocationSource {
    data object None : LocationSource
    data class Search(val query: String) : LocationSource
    data object Geolocation : LocationSource
}

val LocationSourceSaver = Saver<LocationSource, List<String>>(
    save = { source ->
        when (source) {
            LocationSource.None -> listOf("none")
            is LocationSource.Search -> listOf("search", source.query)
            LocationSource.Geolocation -> listOf("geolocation")
        }
    },
    restore = { saved ->
        when (saved.first()) {
            "search" -> LocationSource.Search(saved[1])
            "geolocation" -> LocationSource.Geolocation
            else -> LocationSource.None
        }
    }
)