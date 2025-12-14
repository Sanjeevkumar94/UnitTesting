package com.example.unittesting

import android.content.Context
import com.google.gson.Gson

class QuoteManager {

    var quoteList = emptyArray<Quote>()
    var currentQuotesIndex = 0

    fun populateQuoteFromAssests(context: Context,fileName: String){

//        val inputStrem = context.assets.open("quotes.json")
        val inputStrem = context.assets.open(fileName)
        val size = inputStrem.available()
        val buffer = ByteArray(size)
        inputStrem.read(buffer)
        inputStrem.close()
        val json = String(buffer, Charsets.UTF_8)
        val gson = Gson()
        quoteList = gson.fromJson(json, Array<Quote>::class.java)


    }

    fun populateQuotes(quotes: Array<Quote>){
        quoteList = quotes
    }

    fun getNextQuote(): Quote{
        if(currentQuotesIndex==quoteList.size-1) {
            return quoteList[currentQuotesIndex]
        }
       return quoteList[++currentQuotesIndex]
    }

    fun getPreviousQuote(): Quote{
        if(currentQuotesIndex==0) {
            return quoteList[currentQuotesIndex]
        }
       return quoteList[--currentQuotesIndex]
    }
}