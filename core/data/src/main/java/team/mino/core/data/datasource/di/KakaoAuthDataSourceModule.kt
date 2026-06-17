package team.mino.core.data.datasource.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import team.mino.core.data.datasource.KakaoAuthDataSource
import team.mino.core.data.datasource.KakaoAuthDataSourceImpl
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class KakaoAuthDataSourceModule {
    @Binds
    @Singleton
    abstract fun bindKakaoAuthDataSource(impl: KakaoAuthDataSourceImpl): KakaoAuthDataSource
}
