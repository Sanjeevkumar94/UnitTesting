package com.example.unittesting.utility

import com.example.unittesting.LOGIN_STATUS
import com.example.unittesting.UserRepository
import com.example.unittesting.UserService
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import org.mockito.ArgumentMatchers.anyString
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.MockitoAnnotations

class UserTestService
{

    @Mock
    lateinit var userRepository: UserRepository


    @Before
    fun startUp(){


        MockitoAnnotations.openMocks(this)
        Mockito.`when`(userRepository.loginUser(anyString(),anyString())).thenReturn(LOGIN_STATUS.INVALID_USER)

    }

    @After
    fun after(){






    }


    @Test
    fun testUser(){
        val userService = UserService(userRepository)

        val result =userService.loginUser("dklsjd","sdjkss")


        Assert.assertEquals("Invalid User",result)
    }
}