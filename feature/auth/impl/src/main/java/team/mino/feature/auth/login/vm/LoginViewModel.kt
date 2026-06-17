package team.mino.feature.auth.login.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import team.mino.core.common.android.architecture.MviContainer
import team.mino.core.common.android.architecture.mviContainer
import team.mino.core.domain.usecase.LoginWithKakaoUseCase
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginWithKakaoUseCase: LoginWithKakaoUseCase,
) : ViewModel(),
    MviContainer<LoginUiState, LoginSideEffect> by mviContainer(LoginUiState()) {
    fun processIntent(intent: LoginIntent) {
        when (intent) {
            LoginIntent.ClickKakaoLogin -> viewModelScope.launch {
                postSideEffect(LoginSideEffect.LaunchKakaoLogin)
            }
        }
    }

    fun onKakaoTokenReceived(
        accessToken: String,
        refreshToken: String?,
    ) {
        viewModelScope.launch {
            updateState { copy(isLoading = true) }
            loginWithKakaoUseCase(accessToken, refreshToken)
                .onSuccess {
                    updateState { copy(isLoading = false, isLoggedIn = true) }
                    postSideEffect(LoginSideEffect.LoginSuccess)
                }.onFailure { e ->
                    updateState { copy(isLoading = false) }
                    postSideEffect(LoginSideEffect.ShowError(e.message ?: "로그인에 실패했습니다."))
                }
        }
    }

    fun onKakaoLoginFailed(error: Throwable) {
        viewModelScope.launch {
            postSideEffect(LoginSideEffect.ShowError(error.message ?: "카카오 로그인에 실패했습니다."))
        }
    }
}
