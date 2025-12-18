package com.example.unittesting

import androidx.arch.core.executor.ArchTaskExecutor
import androidx.arch.core.executor.TaskExecutor
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Rule
import org.junit.Test


class QuotesDaoTest {

    lateinit var quoteDataBase: QuoteDataBase
    lateinit var quotesDao: QuotesDao

    @Before
    fun setUp() {

        quoteDataBase = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            QuoteDataBase::class.java,

            ).allowMainThreadQueries().build()

        quotesDao = quoteDataBase.quoteDao()
    }

    @After
    fun tearDown() {

        quoteDataBase.close()

    }


    @Test
    fun insertQuotes_expectedSingleQuote() = runBlocking{
        val quote = Quote(1,"Health is best","Sanj")
        quotesDao.insertQuote(quote)

       val result =  quotesDao.getQuotes().first()

        Assert.assertEquals(1,result.size)
        Assert.assertEquals("Health is best",result[0].text)
    }


    @Test
    fun delete_ExpectedZero() =runBlocking{

        val quote = Quote(1,"Health is best","Sanj")
        quotesDao.insertQuote(quote)

        quotesDao.delete()

        val result =  quotesDao.getQuotes().first()

        Assert.assertEquals(0,result.size)


    }
}