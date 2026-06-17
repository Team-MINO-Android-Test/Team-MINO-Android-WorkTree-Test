package team.mino.feature.auth.login.screen

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.kakao.sdk.auth.model.OAuthToken
import com.kakao.sdk.user.UserApiClient
import team.mino.core.common.ui.architecture.CollectSideEffect
import team.mino.feature.auth.login.vm.LoginSideEffect
import team.mino.feature.auth.login.vm.LoginViewModel

@Composable
internal fun LoginRoute(
    onLoginSuccess: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    CollectSideEffect(viewModel.sideEffect) { effect ->
        when (effect) {
            is LoginSideEffect.LaunchKakaoLogin -> {
                val callback: (OAuthToken?, Throwable?) -> Unit = { token, error ->
                    if (error != null) {
                        viewModel.onKakaoLoginFailed(error)
                    } else if (token != null) {
                        viewModel.onKakaoTokenReceived(token.accessToken, token.refreshToken)
                    }
                }
                if (UserApiClient.instance.isKakaoTalkLoginAvailable(context)) {
                    UserApiClient.instance.loginWithKakaoTalk(context, callback = callback)
                } else {
                    UserApiClient.instance.loginWithKakaoAccount(context, callback = callback)
                }
            }
            is LoginSideEffect.ShowError -> {
                Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
            }
            is LoginSideEffect.LoginSuccess -> onLoginSuccess()
        }
    }

    LoginScreen(
        state = state,
        onIntent = viewModel::processIntent,
        modifier = modifier,
    )
}
