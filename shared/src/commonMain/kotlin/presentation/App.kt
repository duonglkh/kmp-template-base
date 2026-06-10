package presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil3.ImageLoader
import coil3.annotation.ExperimentalCoilApi
import coil3.compose.setSingletonImageLoaderFactory
import coil3.fetch.NetworkFetcher
import common.Context
import di.appModule
import org.koin.compose.KoinApplication
import presentation.navigation.AppNavigation
import presentation.theme.AppTheme

@OptIn(ExperimentalCoilApi::class)
@Composable
internal fun App(context: Context) {

    KoinApplication(application = {
        modules(appModule(context))
    }) {

        setSingletonImageLoaderFactory { ctx ->
            ImageLoader.Builder(ctx)
                .components { add(NetworkFetcher.Factory()) }
                .build()
        }

        AppTheme {
            val navigator = rememberNavController()
            Box(modifier = Modifier.fillMaxSize()) {
                NavHost(
                    navController = navigator,
                    startDestination = AppNavigation.Home,
                    modifier = Modifier.fillMaxSize()
                ) {
                    composable<AppNavigation.Home> {
                        HomeScreen()
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeScreen() {
    Scaffold { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            Text(
                text = "Hello from kmp-template-base 🚀",
                modifier = Modifier.padding(24.dp),
            )
        }
    }
}

