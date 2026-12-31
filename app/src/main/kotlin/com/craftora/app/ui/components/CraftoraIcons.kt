package com.craftora.app.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.FilterList
import androidx.compose.material.icons.rounded.Handyman
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.NotificationsNone
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Semantic icon catalog for Craftora so iconography stays uniform across screens.
 */
object CraftoraIcons {
    // Primary navigation destinations (active / inactive)
    val Home: ImageVector = Icons.Rounded.Home
    val HomeOutlined: ImageVector = Icons.Outlined.Home
    val Map: ImageVector = Icons.Rounded.Explore
    val MapOutlined: ImageVector = Icons.Outlined.Explore
    val Learn: ImageVector = Icons.AutoMirrored.Rounded.MenuBook
    val Saved: ImageVector = Icons.Rounded.Bookmark
    val SavedOutlined: ImageVector = Icons.Outlined.BookmarkBorder
    val Profile: ImageVector = Icons.Rounded.Person
    val ProfileOutlined: ImageVector = Icons.Outlined.Person

    // Actions & navigation controls
    val Back: ImageVector = Icons.AutoMirrored.Rounded.ArrowBack
    val Forward: ImageVector = Icons.AutoMirrored.Rounded.ArrowForward
    val ChevronRight: ImageVector = Icons.Rounded.ChevronRight
    val Search: ImageVector = Icons.Rounded.Search
    val Filter: ImageVector = Icons.Rounded.FilterList
    val Close: ImageVector = Icons.Rounded.Close
    val Share: ImageVector = Icons.Rounded.Share
    val Refresh: ImageVector = Icons.Rounded.Refresh
    val Notifications: ImageVector = Icons.Rounded.NotificationsNone

    // Craft domain & learning
    val Location: ImageVector = Icons.Rounded.LocationOn
    val Craft: ImageVector = Icons.Rounded.Palette
    val Craftsmanship: ImageVector = Icons.Rounded.Handyman
    val Quiz: ImageVector = Icons.Rounded.Quiz
    val Star: ImageVector = Icons.Rounded.Star

    // Theme & feedback
    val DarkMode: ImageVector = Icons.Rounded.DarkMode
    val LightMode: ImageVector = Icons.Rounded.LightMode
    val Success: ImageVector = Icons.Rounded.CheckCircle
    val Warning: ImageVector = Icons.Rounded.WarningAmber
    val Error: ImageVector = Icons.Rounded.ErrorOutline
    val Info: ImageVector = Icons.Rounded.Info
}
