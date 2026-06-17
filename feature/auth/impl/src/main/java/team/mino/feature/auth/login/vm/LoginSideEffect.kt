package team.mino.feature.auth.login.vm

import team.mino.core.common.android.architecture.SideEffect

sealed interface LoginSideEffect : SideEffect {
    data object LaunchKakaoLogin : LoginSideEffect

    data class ShowError(val message: String) : LoginSideEffect

    data object LoginSuccess : LoginSideEffect
}
