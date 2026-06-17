package team.mino.feature.auth.di

import android.content.Context
import android.content.Intent
import team.mino.core.navigation.activity.BaseActivityLauncher
import team.mino.core.navigation.activity.intentOf
import team.mino.feature.auth.AuthActivity
import team.mino.feature.auth.api.AuthLauncher
import javax.inject.Inject

internal class AuthLauncherImpl @Inject constructor() : BaseActivityLauncher(), AuthLauncher {
    override fun createIntent(context: Context): Intent = context.intentOf<AuthActivity>()
}
