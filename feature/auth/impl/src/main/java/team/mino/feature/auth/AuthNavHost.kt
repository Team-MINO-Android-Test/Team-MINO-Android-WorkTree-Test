package team.mino.feature.auth

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import team.mino.core.navigation.screen.MinoNavHost
import team.mino.core.navigation.screen.screen
import team.mino.feature.auth.login.screen.LoginRoute

@Composable
internal fun AuthNavHost(
    onLoginSuccess: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val navController = rememberNavController()
    MinoNavHost(navController, LoginMain, modifier) {
        screen<LoginMain> {
            LoginRoute(onLoginSuccess = onLoginSuccess)
        }
    }
}
