package com.example.unittesting.repository

import com.example.unittesting.api.ProductsApi
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MockWebServerTest {


    lateinit var mockWebServer: MockWebServer
    lateinit var productApi: ProductsApi


    @Before
    fun setup() {

        mockWebServer = MockWebServer()
        productApi = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/"))
            .addConverterFactory(GsonConverterFactory.create())
            .build().create(ProductsApi::class.java)

    }

    @Test
    fun get_Product_Empty_List() = runTest {

        val mockResponse = MockResponse()
        mockResponse.setBody("[]")
        mockWebServer.enqueue(mockResponse)

        val response = productApi.getProducts()
        mockWebServer.takeRequest()

        Assert.assertEquals(true, response.body()!!.isEmpty())

    }


    @Test
    fun get_Product_Data() = runTest {

        val mockResponse = MockResponse()
        val content = Helper.readFileResource("product.json")

        mockResponse.setBody(content)
        mockResponse.setResponseCode(200)

        mockWebServer.enqueue(mockResponse)

        val response = productApi.getProducts()
        mockWebServer.takeRequest()

        Assert.assertEquals(4, response.body()!!.size)

    }

    @Test
    fun get_Product_Error() = runTest {

        val mockResponse = MockResponse()

        mockResponse.setBody("Something went wrong")
        mockResponse.setResponseCode(404)

        mockWebServer.enqueue(mockResponse)

        val response = productApi.getProducts()
        mockWebServer.takeRequest()

        Assert.assertEquals(false, response.isSuccessful)
        Assert.assertEquals(404, response.code())

    }


    @After
    fun tearDown() {
        mockWebServer.shutdown()
    }


}