package com.example.unittesting

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import app.cash.turbine.test
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test

class FlowDbTesting {


    lateinit var quoteDataBase: QuoteDataBase
    lateinit var quotesDao: QuotesDao


    @Before
    fun setup(){

        quoteDataBase = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            QuoteDataBase::class.java,

            ).allowMainThreadQueries().build()

        quotesDao = quoteDataBase.quoteDao()
    }


    @Test
    fun flow_testing()= runTest {
        val quote = Quote(1,"Health is best","Sanj")
        val quote2 = Quote(2,"Health is best","Sanj")

        quotesDao.insertQuote(quote)

        launch {
            delay(500)
            quotesDao.insertQuote(quote2)

        }
        quotesDao.getQuotes().test {
            val result: List<Quote> = awaitItem()
            Assert.assertEquals(1,result.size)
         val result2: List<Quote> = awaitItem()
            Assert.assertEquals(2,result2.size)

            cancel()
        }

    }


    @After
    fun tearDown() {

        quoteDataBase.close()

    }



}