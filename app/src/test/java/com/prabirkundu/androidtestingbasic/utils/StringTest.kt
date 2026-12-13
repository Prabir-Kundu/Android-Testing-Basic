package com.prabirkundu.androidtestingbasic.utils

import org.junit.Assert.assertEquals
import org.junit.Test

class StringTest {
    @Test
    fun testStringReversal_EmptyString_expectedEmptyString(){
        val sut = Helper()
        val result = sut.reverseString("")
        assertEquals("",result)
    }

    @Test
    fun testStringReversal_StringChar_expectedSingleChar(){
        val sut = Helper()
        val result = sut.reverseString("a")
        assertEquals("a",result)
    }

    @Test
    fun testStringReversal_ValidInput_expectedSameString(){
        val sut = Helper()
        val result = sut.reverseString("Prabir")
        assertEquals("ribarP",result)
    }

    @Test(expected = IllegalArgumentException::class)
    fun testStringReversal_NullValidInput_expectedException(){
        val sut = Helper()
        val result = sut.reverseString(null)
    }
}