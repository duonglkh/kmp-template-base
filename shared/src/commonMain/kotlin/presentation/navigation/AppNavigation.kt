package presentation.navigation

import kotlinx.serialization.Serializable

/**
 * Top-level destinations for the app's NavHost.
 * Replace `Home` (and add siblings) once you wire your first real screens.
 */
@Serializable
sealed interface AppNavigation {

    @Serializable
    data object Home : AppNavigation

}
