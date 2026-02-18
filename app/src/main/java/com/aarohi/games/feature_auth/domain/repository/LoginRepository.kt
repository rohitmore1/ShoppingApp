package com.aarohi.games.feature_auth.domain.repository

import com.aarohi.games.core.util.Resource
import com.aarohi.games.feature_auth.data.remote.request.LoginRequest

interface LoginRepository {
    suspend fun login(loginRequest: LoginRequest, rememberMe: Boolean): Resource<Unit>
    suspend fun autoLogin(): Resource<Unit>
    suspend fun logout(): Resource<Unit>
}
