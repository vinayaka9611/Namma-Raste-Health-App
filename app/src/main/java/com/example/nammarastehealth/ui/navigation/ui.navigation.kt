package com.example.nammarastehealth.ui.navigation

sealed class Screen(val route: String) {

    object Dashboard : Screen("dashboard")

    object Roads : Screen("roads")

    object Reports : Screen("reports")
}
