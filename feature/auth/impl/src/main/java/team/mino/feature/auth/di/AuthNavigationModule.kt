package team.mino.feature.auth.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityRetainedComponent
import dagger.hilt.android.scopes.ActivityRetainedScoped
import team.mino.feature.auth.api.AuthLauncher

@Module
@InstallIn(ActivityRetainedComponent::class)
internal abstract class AuthNavigationModule {
    @Binds
    @ActivityRetainedScoped
    abstract fun bindAuthLauncher(impl: AuthLauncherImpl): AuthLauncher
}
