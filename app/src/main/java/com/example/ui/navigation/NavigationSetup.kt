package com.example.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.ContactMail
import androidx.compose.material.icons.filled.DesignServices
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.ContactMail
import androidx.compose.material.icons.outlined.DesignServices
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(
    val route: String,
    val title: String,
    val iconFilled: ImageVector,
    val iconOutlined: ImageVector
) {
    object Home : Screen(
        route = "home",
        title = "Home",
        iconFilled = Icons.Filled.Home,
        iconOutlined = Icons.Outlined.Home
    )
    object Services : Screen(
        route = "services",
        title = "Services",
        iconFilled = Icons.Filled.DesignServices,
        iconOutlined = Icons.Outlined.DesignServices
    )
    object Projects : Screen(
        route = "projects",
        title = "Projects",
        iconFilled = Icons.Filled.Business,
        iconOutlined = Icons.Outlined.Business
    )
    object About : Screen(
        route = "about",
        title = "About",
        iconFilled = Icons.Filled.Info,
        iconOutlined = Icons.Outlined.Info
    )
    object Contact : Screen(
        route = "contact",
        title = "Contact",
        iconFilled = Icons.Filled.ContactMail,
        iconOutlined = Icons.Outlined.ContactMail
    )
}

val NavigationScreens = listOf(
    Screen.Home,
    Screen.Services,
    Screen.Projects,
    Screen.About,
    Screen.Contact
)
