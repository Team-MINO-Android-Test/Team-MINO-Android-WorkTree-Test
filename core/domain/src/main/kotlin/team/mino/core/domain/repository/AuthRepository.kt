package team.mino.core.domain.repository

import team.mino.core.domain.model.AuthToken

interface AuthRepository {
    suspend fun loginWithKakao(
        accessToken: String,
        refreshToken: String?,
    ): Result<AuthToken>

    fun getStoredToken(): AuthToken?
}
