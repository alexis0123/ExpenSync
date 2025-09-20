package com.ab.expensync.ui.sampleNav

sealed class SampleScreen(val route: String) {
    data object Home: SampleScreen("home")
    data object Detail: SampleScreen("Detail/{name}") {
        fun createRoute(name: String) = "Detail/$name"
    }
    data object Settings: SampleScreen("Settings")
}