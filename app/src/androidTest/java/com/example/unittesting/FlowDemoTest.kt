package com.example.unittesting

import app.cash.turbine.test
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Assert.*
import org.junit.Test

class FlowDemoTest {
    @Test
    fun getDemo() = runTest {

        val objectFlow = FlowDemo()

        objectFlow.getDemo().test {

            val result: Int = awaitItem()
            assertEquals(1, result)
        }

    }

}