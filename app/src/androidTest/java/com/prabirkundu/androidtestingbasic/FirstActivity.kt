package com.prabirkundu.androidtestingbasic


import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.util.regex.Pattern.matches

@RunWith(AndroidJUnit4::class)
class FirstActivityTest {

    @get:Rule
    val activityScenarioRule = ActivityScenarioRule(FirstActivity::class.java)

    @Test
    fun testSubmitButton_expectedCorrectValues() {
        onView(withId(R.id.edtTitle)).perform(typeText("Hello"))
        onView(withId(R.id.edtDesc)).perform(typeText("Lorem Ipsum is simply dummy"),closeSoftKeyboard())
        onView(withId(R.id.btnSave)).perform(click())
        onView(withId(R.id.tvTitle)).check(matches(withText("Title: Hello")))
        onView(withId(R.id.tvDesc)).check(matches(withText("Desc: Lorem Ipsum is simply dummy")))
    }
}