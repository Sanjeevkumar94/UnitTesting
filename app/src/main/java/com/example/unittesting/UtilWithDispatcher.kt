package com.example.unittesting

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class UtilWithDispatcher(val dispatcher: CoroutineDispatcher) {

    var state=""

    suspend fun getCountry(): String{
        CoroutineScope(dispatcher).launch {
            delay(1000)
        }
        return "India"
    }

     fun getState(){
        CoroutineScope(dispatcher).launch {
            state = "Punjab"

        }
    }
}