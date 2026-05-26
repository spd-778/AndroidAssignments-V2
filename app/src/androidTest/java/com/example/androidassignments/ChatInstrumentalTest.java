package com.example.androidassignments;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

@RunWith(AndroidJUnit4.class)
public class ChatInstrumentalTest {

    @Rule
    public ActivityScenarioRule<ChatWindow> activityRule =
            new ActivityScenarioRule<>(ChatWindow.class);

    @Test
    public void testSendMessage() {
        String testMessage = "Hello Android!";
        onView(withId(R.id.chatEditText)).perform(typeText(testMessage));
        onView(withId(R.id.sendButton)).perform(click());

        // Check if message is in ListView
        onView(withText(testMessage)).check(matches(isDisplayed()));
        
        // Check if EditText is cleared
        onView(withId(R.id.chatEditText)).check(matches(withText("")));
    }
}