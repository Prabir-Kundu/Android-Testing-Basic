package com.prabirkundu.androidtestingbasic.RoomDB

import android.R.attr.value
import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface QuotesDao {
    @Insert
    suspend fun insertQuote(quote: QuoteEntity)

    @Update
    suspend fun updateQuote(quote: QuoteEntity)

    @Query("DELETE FROM quote")
    suspend fun delete()

    @Query( "SELECT * FROM quote")
    fun getQuotes(): LiveData<List<QuoteEntity>>

    @Query("SELECT * FROM quote where id = :quoteId")
    suspend fun getQuoteById(quoteId: Int): QuoteEntity
}