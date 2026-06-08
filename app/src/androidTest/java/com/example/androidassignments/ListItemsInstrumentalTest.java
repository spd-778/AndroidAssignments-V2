package com.example.androidassignments;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

@RunWith(AndroidJUnit4.class)
public class ListItemsInstrumentalTest {

    @Rule
    public ActivityScenarioRule<ListItemsActivity> activityRule =
            new ActivityScenarioRule<>(ListItemsActivity.class);

    @Test
    public void testUiElementsVisible() {
        onView(withId(R.id.switch1)).check(matches(isDisplayed()));
        onView(withId(R.id.checkBox)).check(matches(isDisplayed()));
        onView(withId(R.id.imageButton)).check(matches(isDisplayed()));
    }

    @Test
    public void testSwitchToggle() {
        onView(withId(R.id.switch1)).perform(click());
        onView(withId(R.id.switch1)).check(matches(isDisplayed()));
    }

    @Test
    public void testCheckBoxDialog() {
        onView(withId(R.id.checkBox)).perform(click());
        
        // Check if dialog is displayed by checking for its positive/negative button text
        onView(withText(R.string.yes)).check(matches(isDisplayed()));
        onView(withText(R.string.no)).check(matches(isDisplayed()));
        
        // Dismiss
        onView(withText(R.string.no)).perform(click());
    }
}