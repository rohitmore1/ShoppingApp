package com.aarohi.games.feature_cart.domain.repository

import com.aarohi.games.core.util.Resource
import com.aarohi.games.feature_cart.domain.model.CartProduct
import kotlinx.coroutines.flow.Flow

interface CartRepository {
    suspend fun getAllCartItems(id: Int): Flow<Resource<List<CartProduct>>>
}