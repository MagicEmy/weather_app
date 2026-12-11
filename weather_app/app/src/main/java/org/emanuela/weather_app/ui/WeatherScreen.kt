package org.emanuela.weather_app.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource

@Composable
fun WeatherScreen() {
    var selectedTab by remember {
        mutableStateOf(WeatherTab.Currently)
    }
    Scaffold(
        bottomBar = {
            WeatherBottomBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.Companion
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Companion.Center
        ) {
            Text(selectedTab.label)
        }
    }
}

@Composable
fun WeatherBottomBar(
    selectedTab: WeatherTab,
    onTabSelected: (WeatherTab) -> Unit,
    modifier: Modifier = Modifier.Companion,
) {
    NavigationBar(modifier = modifier) {
        WeatherTab.entries.forEach { tab ->
            NavigationBarItem(
                selected = tab == selectedTab,
                onClick = { onTabSelected(tab) },
                icon = { Icon(painterResource(tab.iconRes), contentDescription = null) },
                label = { Text(tab.label) },
            )
        }
    }
}