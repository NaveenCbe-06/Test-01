package com.craftora.app.ui.navigation

import androidx.compose.ui.graphics.vector.ImageVector
import com.craftora.app.ui.components.CraftoraIcons

/**
 * The exact five primary bottom navigation destinations for Craftora.
 */
enum class CraftoraDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val contentDescription: String
) {
    HOME(
        route = "home",
        label = "Home",
        selectedIcon = CraftoraIcons.Home,
        unselectedIcon = CraftoraIcons.HomeOutlined,
        contentDescription = "Navigate to Home"
    ),
    MAP(
        route = "map",
        label = "Map",
        selectedIcon = CraftoraIcons.Map,
        unselectedIcon = CraftoraIcons.MapOutlined,
        contentDescription = "Navigate to Map"
    ),
    LEARN(
        route = "learn",
        label = "Learn",
        selectedIcon = CraftoraIcons.Learn,
        unselectedIcon = CraftoraIcons.Learn,
        contentDescription = "Navigate to Learn"
    ),
    SAVED(
        route = "saved",
        label = "Saved",
        selectedIcon = CraftoraIcons.Saved,
        unselectedIcon = CraftoraIcons.SavedOutlined,
        contentDescription = "Navigate to Saved"
    ),
    PROFILE(
        route = "profile",
        label = "Profile",
        selectedIcon = CraftoraIcons.Profile,
        unselectedIcon = CraftoraIcons.ProfileOutlined,
        contentDescription = "Navigate to Profile"
    )
}
