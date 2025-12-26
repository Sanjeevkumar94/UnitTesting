package com.example.unittesting

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow

class FlowDemo {


    fun getDemo() = flow<Int>{
        emit(1)
        delay(1)
        emit(2)
        delay(1000)

    }


}