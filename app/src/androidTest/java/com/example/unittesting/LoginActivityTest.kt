package com.example.unittesting

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.activityScenarioRule
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test

class LoginActivityTest {


    @get:Rule
    val activityScenarioRule = activityScenarioRule<LoginActivity>()


    @Test
    fun testEmail_expectedCorrect(){
        onView(withId(R.id.email)).perform(typeText("ram@gmail.com"),closeSoftKeyboard())
        onView(withId(R.id.btn_submit)).perform(click())
        onView(withId(R.id.tv_home)).check(matches(withText("Your email is ram@gmail.com")))
    }

}