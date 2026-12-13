package com.prabirkundu.androidtestingbasic

import android.content.Context
import com.google.gson.Gson

class QuoteManager {
    var quoteList = emptyArray<QuoteModel>()
    var currentQuoteIndex = 0

    fun populateQuoteFromAssets(context: Context, fileName: String){
        val inputStream = context.assets.open(fileName)
        val size:Int = inputStream.available()
        val buffer = ByteArray(size)
        inputStream.read(buffer)
        inputStream.close()
        val json = String(buffer, Charsets.UTF_8)
        val gson = Gson()
        quoteList = gson.fromJson(json, Array<QuoteModel>::class.java)
    }

    fun populateQuotes(quotes:Array<QuoteModel>){
        quoteList = quotes
    }

    fun getCurrentQuote(): QuoteModel {
        return quoteList[currentQuoteIndex]
    }

    fun getNextQuotes(): QuoteModel{
        if(currentQuoteIndex == quoteList.size - 1)
            return quoteList[currentQuoteIndex]
        else
            return quoteList[++currentQuoteIndex]
    }

    fun getPreviousQuote(): QuoteModel{
        if (currentQuoteIndex == 0)
            return quoteList[currentQuoteIndex]
        else
            return quoteList[--currentQuoteIndex]
    }

}