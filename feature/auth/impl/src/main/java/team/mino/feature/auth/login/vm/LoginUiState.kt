package team.mino.feature.auth.login.vm

import team.mino.core.common.android.architecture.UiState

data class LoginUiState(
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
) : UiState
