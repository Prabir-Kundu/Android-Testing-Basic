package com.prabirkundu.androidtestingbasic.utils

class Helper {
    fun isPallindrome(input: String): Boolean {
        var i = 0
        var j = input.length - 1
        var result = true

        while (i < j) {
            if (input[i] != input[j]) {
                result = false
                break
            }
            i++
            j--
        }
        return result;
    }

    fun validPassword(input: String) = when{
        input.isBlank() -> {
            "Password is required field"
        }
        input.length < 6 -> {
            "Length of the password should be grater then 6"
        }
        input.length > 15 -> {
            "Length of the password should be less then 15"
        }
        else -> {
            "Valid"
        }
    }

    fun reverseString(input: String?): String {
        if(input == null){
            throw IllegalArgumentException("Input String is Required")
        }
        var chars = input.toCharArray()
        var i = 0
        var j = chars.size - 1
        while(i<j){
            val temp = chars[i]
            chars[i] = chars[j]
            chars[j] = temp
            i++
            j--
        }
        return chars.joinToString("")
    }

}