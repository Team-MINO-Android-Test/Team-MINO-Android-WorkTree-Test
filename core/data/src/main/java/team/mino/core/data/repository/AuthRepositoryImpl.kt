package team.mino.core.data.repository

import team.mino.core.data.datasource.KakaoAuthDataSource
import team.mino.core.domain.model.AuthToken
import team.mino.core.domain.repository.AuthRepository
import javax.inject.Inject

internal class AuthRepositoryImpl @Inject constructor(
    private val kakaoAuthDataSource: KakaoAuthDataSource,
) : AuthRepository {
    override suspend fun loginWithKakao(
        accessToken: String,
        refreshToken: String?,
    ): Result<AuthToken> =
        runCatching {
            val token = AuthToken(accessToken = accessToken, refreshToken = refreshToken)
            kakaoAuthDataSource.saveToken(token)
            token
        }

    override fun getStoredToken(): AuthToken? = kakaoAuthDataSource.getToken()
}
