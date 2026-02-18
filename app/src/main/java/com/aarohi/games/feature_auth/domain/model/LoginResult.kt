package com.aarohi.games.feature_auth.domain.model

import com.aarohi.games.core.util.Resource

data class LoginResult(
    val passwordError: String? = null,
    val usernameError: String? = null,
    val result: Resource<Unit>? = null
)
