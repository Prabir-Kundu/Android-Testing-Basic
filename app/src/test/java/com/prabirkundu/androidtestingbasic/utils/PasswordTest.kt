package com.prabirkundu.androidtestingbasic.utils

import junit.framework.TestCase.assertEquals
import org.junit.Test

class PasswordTest {
    @Test
    fun validatePassword_blankInput_expectedRequiredField(){
        val sut = Helper()
        val result = sut.validPassword("   ")
        assertEquals("Password is required field",result)
    }

    @Test
    fun validatePassword_2CharInput_expectedValidationMsg(){
        val sut = Helper()
        val result = sut.validPassword("ab")
        assertEquals("Length of the password should be grater then 6",result)
    }

    @Test
    fun validatePassword_CorrectInput_expectedValidPassword(){
        val sut = Helper()
        val result = sut.validPassword("Pass123")
        assertEquals("Valid",result)
    }
}