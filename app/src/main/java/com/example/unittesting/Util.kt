package com.example.unittesting

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class Util {


    suspend fun getUser(): String{
        delay(1000)
        return "Ram"
    }


    suspend fun getData(): String{
        CoroutineScope(Dispatchers.Main).launch {
            delay(1000)

        }
        return "Sham"
    }


    suspend fun getAddress(): String{
        CoroutineScope(Dispatchers.IO).launch {
            delay(1000)
        }
        return "Morinda"
    }
}