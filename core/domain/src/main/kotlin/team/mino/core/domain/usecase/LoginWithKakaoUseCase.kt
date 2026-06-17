package team.mino.core.domain.usecase

import team.mino.core.domain.model.AuthToken
import team.mino.core.domain.repository.AuthRepository
import javax.inject.Inject

class LoginWithKakaoUseCase @Inject constructor(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(
        accessToken: String,
        refreshToken: String?,
    ): Result<AuthToken> = authRepository.loginWithKakao(accessToken, refreshToken)
}
