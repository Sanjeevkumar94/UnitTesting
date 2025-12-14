package com.example.unittesting.utility

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class UtilsTest {

    lateinit var utils: Utils
    @Before
    fun setUp() {
        utils = Utils()

    }

    @Test
    fun validPassword_blankInput_expectedRequiredField() {
        assertEquals("Psssword is required field",utils.validPassword(""))
    }

    @Test
    fun validPassword_2Char_expectedLengthValidation() {
        assertEquals("length should be greater than 6",utils.validPassword("123"))
    }

    @Test
    fun validPassword_16Char_expectedLengthValidation() {
        assertEquals("length should be less than 15",utils.validPassword("1111111111111111"))
    }
    @Test
    fun validPassword() {
        assertEquals("valid",utils.validPassword("124567"))
    }


    @Test
    fun check_String_Reverse(){
        assertEquals("olleh",utils.reverseString("hello"))
    }

    @Test(expected = IllegalArgumentException::class)
    fun check_Null(){
        utils.reverseString(null)
    }
}