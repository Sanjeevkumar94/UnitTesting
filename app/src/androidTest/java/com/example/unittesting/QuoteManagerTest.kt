package com.example.unittesting

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.After
import org.junit.Assert
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import java.io.FileNotFoundException

class QuoteManagerTest {

    lateinit var quoteManager: QuoteManager

    @Before
    fun before(){
        quoteManager = QuoteManager()
    }
    val context = ApplicationProvider.getApplicationContext<Context>()


    @Test(expected = FileNotFoundException::class)
    fun populate_quote_from_assests_file_not_found_exception() {
        quoteManager.populateQuoteFromAssests(context,"")
    }

    @Test
    fun file_working(){
        quoteManager.populateQuoteFromAssests(context,"quotes.json")
        assertEquals(90,quoteManager.quoteList.size)
    }

    @Test
    fun check_next_quote(){
        quoteManager.populateQuoteFromAssests(context,"quotes.json")
        val quote =quoteManager.getNextQuote()
        assertEquals("Oscar Wilde",quote.author)

    }

}