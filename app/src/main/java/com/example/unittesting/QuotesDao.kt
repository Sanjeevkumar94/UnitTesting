package com.example.unittesting

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow


@Dao
interface QuotesDao {


    @Insert
    suspend fun insertQuote(quote: Quote)

    @Query("SELECT * FROM quote")
    fun getQuotes(): Flow<List<Quote>>


    @Query("DELETE FROM QUOTE")
    suspend fun delete()

}