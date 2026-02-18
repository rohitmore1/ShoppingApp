package com.aarohi.games.feature_products.domain.repository

import com.aarohi.games.core.util.Resource
import com.aarohi.games.feature_products.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductsRepository {
    suspend fun getProducts(): Flow<Resource<List<Product>>>
    suspend fun getProductCategories(): List<String>
}