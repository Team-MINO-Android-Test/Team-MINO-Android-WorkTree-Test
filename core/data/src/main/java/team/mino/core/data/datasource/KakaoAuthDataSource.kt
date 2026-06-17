package team.mino.core.data.datasource

import team.mino.core.domain.model.AuthToken

interface KakaoAuthDataSource {
    fun saveToken(token: AuthToken)

    fun getToken(): AuthToken?
}
