package com.example.unittesting.utility

import com.example.unittesting.UtilWithDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Rule
import org.junit.Test

class TestCase2 {


    @get:Rule
    val mainCoroutineRule =MainCoroutineRule()


    @Test
    fun getCountry(){

        val utilWithDispatcherClass = UtilWithDispatcher(mainCoroutineRule.testDispatcher)

        runTest {
            Assert.assertEquals("India", utilWithDispatcherClass.getCountry())
        }
    }

    @Test
    fun getState(){

        val utilWithDispatcherClass = UtilWithDispatcher(mainCoroutineRule.testDispatcher)

        runTest {
          utilWithDispatcherClass.getState()
            mainCoroutineRule.testDispatcher.scheduler.advanceUntilIdle()
            Assert.assertEquals("Punjab",utilWithDispatcherClass.state)

        }

    }



}