package com.example.unittesting.repository

import com.example.unittesting.api.ProductsApi
import com.example.unittesting.models.ProductListItem
import com.example.unittesting.utils.NetworkResult
import kotlinx.coroutines.test.runTest
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.MockitoAnnotations
import retrofit2.Response

class ProductRepositoryTest {

    @Mock
    lateinit var productApi: ProductsApi


    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
    }


    @Test
    fun test_Get_Products_EmptyList() = runTest {

        Mockito.`when`(productApi.getProducts()).thenReturn(retrofit2.Response.success(emptyList()))

        val productRepository = ProductRepository(productApi)

        val result = productRepository.getProducts()

        assertEquals(true, result is NetworkResult.Success)
        assertEquals(0, result.data!!.size)

    }


    @Test
    fun test_Get_ProductList() = runTest {

        val list = listOf<ProductListItem>(
            ProductListItem(1, "Pro1", 78.8, "", "", "", null),
            ProductListItem(2, "Pro2", 78.8, "", "", "", null)
        )

        Mockito.`when`(productApi.getProducts()).thenReturn(retrofit2.Response.success(list))
        val productRepository = ProductRepository(productApi)
        val result = productRepository.getProducts()
        assertEquals(true, result is NetworkResult.Success)
        assertEquals(1, result.data!![0].id)


    }


    @Test
    fun test_error() = runTest {

        Mockito.`when`(productApi.getProducts()).thenReturn(Response.error(401,"Unauthorized".toResponseBody()))

        val productRepository = ProductRepository(productApi)

        val result =productRepository.getProducts()

        assertEquals("Something went wrong",result.message)


    }

}