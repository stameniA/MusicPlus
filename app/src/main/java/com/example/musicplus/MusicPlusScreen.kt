package com.example.musicplus



import androidx.annotation.StringRes
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.musicplus.data.DataSource
import com.example.musicplus.screens.HomeScreen
import com.example.musicplus.screens.TipsScreen


enum class MusicScreens(@StringRes val title: Int) {
    START(R.string.start),
    DJ(R.string.dj),
    PRODUCTION(R.string.production)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MusicTopAppBar(
    canNavigateBack: Boolean,
    currentScreen: MusicScreens,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(
            stringResource(currentScreen.title),
            style = MaterialTheme.typography.headlineMedium
        ) },
        colors = TopAppBarDefaults.topAppBarColors(),
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.navigate_up)
                    )
                }
            }
        },
        modifier = Modifier
    )
}


@Composable
fun MusicPlusApp(
    navController: NavHostController = rememberNavController()
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = MusicScreens.valueOf(
        backStackEntry?.destination?.route ?: MusicScreens.START.name
    )

    Scaffold(
        topBar = {
            MusicTopAppBar(
                canNavigateBack = navController.previousBackStackEntry != null,
                currentScreen = currentScreen,
                navigateUp = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = MusicScreens.START.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(MusicScreens.START.name) {
                HomeScreen(
                    onDjClick = { navController.navigate(MusicScreens.DJ.name) },
                    onProductionClick = { navController.navigate(MusicScreens.PRODUCTION.name) }
                )
            }

            composable(MusicScreens.DJ.name) {
                TipsScreen(list = DataSource.DjTipsList)
            }

            composable(MusicScreens.PRODUCTION.name) {
                TipsScreen(list = DataSource.ProductionTipsList)
            }
        }

    }

}
