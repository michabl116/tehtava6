package com.example.eduskunta.navigation

sealed class Screen(val route: String) {
    object List : Screen("list")
    object Detail : Screen("detail/{mpId}") {
        fun create(mpId: Int) = "detail/$mpId"
    }
}
