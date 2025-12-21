package com.example.unittesting.viewmodels

import androidx.arch.core.executor.ArchTaskExecutor
import androidx.arch.core.executor.TaskExecutor
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.ViewModelProvider
import com.example.unittesting.repository.ProductRepository
import com.example.unittesting.utils.NetworkResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.MockitoAnnotations

class MainViewModelTest {

private val testDispatcher = StandardTestDispatcher()

    @Mock
    lateinit var productRepository: ProductRepository


    @get:Rule
    val instantTaskExecutor = InstantTaskExecutorRule()


    @Before
    fun setUp() {




        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
    }


    @Test
    fun test_get_products() = runTest{

        Mockito.`when`(productRepository.getProducts()).thenReturn(NetworkResult.Success(emptyList()))
        val viewModel = MainViewModel(productRepository)
        viewModel.getProducts()
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(0,viewModel.products.getOrAwaitValue().data!!.size)


    }


@Test
    fun test_get_error() = runTest{
        Mockito.`when`(productRepository.getProducts()).thenReturn(NetworkResult.Error("Error"))

        val viewModel = MainViewModel(productRepository)
        viewModel.getProducts()
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(true, viewModel.products.getOrAwaitValue() is NetworkResult.Error)
        assertEquals("Error",viewModel.products.getOrAwaitValue().message)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

}