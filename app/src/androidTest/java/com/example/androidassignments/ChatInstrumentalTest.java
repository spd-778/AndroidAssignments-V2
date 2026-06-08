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
    public void sendButtonExists() {
        onView(withId(R.id.sendButton))
                .check(matches(isDisplayed()));
    }

    @Test
    public void sendMessageTest() {

        onView(withId(R.id.textInput))
                .perform(typeText("Hello"));

        onView(withId(R.id.sendButton))
                .perform(click());

        onView(withText("Hello"))
                .check(matches(isDisplayed()));
    }

    @Test
    public void editTextClearsTest() {

        onView(withId(R.id.textInput))
                .perform(typeText("Test"));

        onView(withId(R.id.sendButton))
                .perform(click());

        onView(withId(R.id.textInput))
                .check(matches(withText("")));
    }

    @Test
    public void sendTwoMessagesTest() {

        onView(withId(R.id.textInput))
                .perform(typeText("One"));

        onView(withId(R.id.sendButton))
                .perform(click());

        onView(withText("One"))
                .check(matches(isDisplayed()));

        onView(withId(R.id.textInput))
                .perform(typeText("Two"));

        onView(withId(R.id.sendButton))
                .perform(click());

        onView(withText("Two"))
                .check(matches(isDisplayed()));
    }
}