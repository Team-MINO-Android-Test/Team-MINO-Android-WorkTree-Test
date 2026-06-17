package team.mino.core.data.datasource

import team.mino.core.domain.model.AuthToken
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class KakaoAuthDataSourceImpl @Inject constructor() : KakaoAuthDataSource {
    private var cachedToken: AuthToken? = null

    override fun saveToken(token: AuthToken) {
        cachedToken = token
    }

    override fun getToken(): AuthToken? = cachedToken
}
