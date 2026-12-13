package com.prabirkundu.androidtestingbasic.utils

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class HelperTest {
    //TODO: What is code coverage? -- UnitTestingNotes.md
    lateinit var helper: Helper
    @Before
    fun setUp(){
        println("Before Every Test Case")
        helper = Helper()
    }

    @After
    fun tearDown(){
        println("After Every Test Case")
    }

    @Test
    fun isPallindrome() {
        // Arrange
        val helper = Helper()
        // Act
        val result = helper.isPallindrome("hello")
        // Assert
        assertEquals(false,result)
    }

    @Test
    fun isPallindrome_inputString_level_expectedTrue() {
        // Arrange
        val helper = Helper()
        // Act
        val result = helper.isPallindrome("level")
        // Assert
        assertEquals(true,result)
    }

}