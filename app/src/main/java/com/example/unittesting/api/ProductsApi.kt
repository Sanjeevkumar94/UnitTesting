package com.example.unittesting.api

import com.example.unittesting.models.ProductListItem
import retrofit2.Response
import retrofit2.http.GET

interface ProductsApi {

        @GET("/products")
    suspend fun getProducts(): Response<List<ProductListItem>>
}