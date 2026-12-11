package org.emanuela.weather_app.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.launch
import org.emanuela.weather_app.R
import org.emanuela.weather_app.ui.theme.Weather_appTheme


@Composable
fun WeatherScreen() {
    val pagerState = rememberPagerState(pageCount = { WeatherTab.entries.size })
    val selectedTab = WeatherTab.entries[pagerState.targetPage]
    val scope = rememberCoroutineScope()
    var locationSource by rememberSaveable(stateSaver = LocationSourceSaver) {
        mutableStateOf(LocationSource.None)
    }
    val query = (locationSource as? LocationSource.Search)?.query.orEmpty()

    val locationText = when (val source = locationSource) {
        LocationSource.None -> null
        is LocationSource.Search -> source.query
        LocationSource.Geolocation -> "Geolocation"
    }

    Scaffold(
        topBar = {
            WeatherTopBar(
                query = query,
                onQueryChange = { text ->
                    locationSource =
                        if (text.isEmpty()) LocationSource.None else LocationSource.Search(text)
                },
                onGeolocationClick = { locationSource = LocationSource.Geolocation }
            )
        },
        bottomBar = {
            WeatherBottomBar(
                selectedTab = selectedTab,
                onTabSelected = { tab ->
                    scope.launch {
                        pagerState.animateScrollToPage(tab.ordinal)
                    }
                }
            )
        }
    ) { innerPadding ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) { page ->
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = WeatherTab.entries[page].label,
                    textAlign = TextAlign.Center,
                )
                if (locationText != null) {
                    Text(
                        text = locationText,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherTopBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onGeolocationClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        title = {
            TextField(
                value = query,
                onValueChange = onQueryChange,
                placeholder = { Text("Search location") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
            )
        },
        actions = {
            IconButton(
                onClick = onGeolocationClick
            ) {
                Icon(
                    painterResource(R.drawable.ic_geolocation),
                    contentDescription = "Geolocation"
                )
            }
        },
        modifier = modifier,
    )
}

@Composable
fun WeatherBottomBar(
    selectedTab: WeatherTab,
    onTabSelected: (WeatherTab) -> Unit,
    modifier: Modifier = Modifier,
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

@Preview(name = "Portrait", showSystemUi = true, device = "spec:width=411dp,height=891dp")
@Preview(name = "Landscape", showSystemUi = true, device = "spec:width=891dp,height=411dp")
@Composable
private fun WeatherScreenPreview() {
    Weather_appTheme {
        WeatherScreen()
    }
}