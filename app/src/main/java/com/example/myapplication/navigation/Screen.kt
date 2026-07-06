package com.example.myapplication.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object AddEdit : Screen("add_edit?taskId={taskId}") {
        fun passTaskId(taskId: String? = null): String {
            return "add_edit?taskId=$taskId"
        }
    }
    object Settings : Screen("settings")
}
