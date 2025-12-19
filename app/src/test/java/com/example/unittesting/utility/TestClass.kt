package com.example.unittesting.utility

import com.example.unittesting.Util
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test

class TestClass {


    private val dispatcher = StandardTestDispatcher()
    lateinit var util: Util

    @Before
    fun setUp(){
        Dispatchers.setMain(dispatcher)
         util = Util()

    }


    @Test
    fun testGetUser(){
        runTest { util.getUser()  }

    }

    @Test
    fun testGetData(){
        val util = Util()
        runTest { util.getData() }
    }

    fun testAddress(){
        var address=""
        runTest {
           address = util.getAddress()
        }
        Assert.assertEquals("Morinda",address)
    }

    @After
    fun tearDown(){
        Dispatchers.resetMain()
    }
}