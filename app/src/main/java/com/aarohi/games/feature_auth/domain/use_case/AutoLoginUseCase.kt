package com.aarohi.games.feature_auth.domain.use_case

import com.aarohi.games.core.util.Resource
import com.aarohi.games.feature_auth.domain.repository.LoginRepository

class AutoLoginUseCase(
    private val loginRepository: LoginRepository
) {
    suspend operator fun invoke(): Resource<Unit> {
        return loginRepository.autoLogin()
    }
}