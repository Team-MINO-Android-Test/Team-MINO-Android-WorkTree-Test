package team.mino.feature.auth.login.vm

import team.mino.core.common.android.architecture.Intent

sealed interface LoginIntent : Intent {
    data object ClickKakaoLogin : LoginIntent
}
