package com.example.unittesting.repository

import com.example.unittesting.api.ProductsApi
import com.example.unittesting.models.ProductListItem
import com.example.unittesting.utils.NetworkResult


 class ProductRepository(
    private val productsAPI: ProductsApi
) {

     suspend fun getProducts(): NetworkResult<List<ProductListItem>> {

        val response = productsAPI.getProducts()

        return if (response.isSuccessful) {

            val responseBody = response.body()

            if (responseBody != null) {
                NetworkResult.Success(responseBody)
            } else {
                NetworkResult.Error(message = "Something went wrong")
            }

        } else {
            NetworkResult.Error(message = "Something went wrong")
        }
    }
}