package com.example.unittesting.utility

import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class HelperTest {

lateinit var helper: Helper
    @Before
    fun setUp(){
        //Arrange
        helper = Helper()
    }

    @After
    fun taerDown(){

    }

    @Test
    fun isPalindrome_expectedFalse() {



        //Act
        val result = helper.isPalindrome("hello")

        //Assert
        assertEquals(false,result)

    }

    @Test
    fun isPalindrome_expectedTrue(){
        //Arrange

        //Act
        val result = helper.isPalindrome("level")

        //Assert
        assertEquals(true,result)
    }

}