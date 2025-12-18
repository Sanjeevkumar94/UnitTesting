package com.example.unittesting

import android.annotation.SuppressLint

class UserService( private val userRepository: UserRepository) {


    @SuppressLint("SuspiciousIndentation")
    fun loginUser(email: String, password: String): String{

    val status = userRepository.loginUser(email,password)
        return when(status){
            LOGIN_STATUS.SUCCESS -> "Logged in Successfull"
            LOGIN_STATUS.INVALID_USER -> "Invalid User"
            LOGIN_STATUS.INVALID_PASSWORD -> "Invalid Password"
        }

    }
}