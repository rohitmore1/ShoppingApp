package com.aarohi.games.feature_profile.data

import com.aarohi.games.feature_auth.data.dto.UserResponseDto
import com.aarohi.games.feature_profile.domain.model.User

internal fun UserResponseDto.toDomain(): User {
    return User(
        address = address,
        email = email,
        id = id,
        name = name,
        password = password,
        phone = phone,
        username = username
    )
}