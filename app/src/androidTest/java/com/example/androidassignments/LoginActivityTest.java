package com.example.androidassignments;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

@RunWith(AndroidJUnit4.class)
public class LoginActivityTest {
    @Rule
    public ActivityScenarioRule<LoginActivity> rule =
            new ActivityScenarioRule<>(LoginActivity.class);

    @Test
    public void emailFieldExists() {
        onView(withId(R.id.emailEditText)).check(matches(isDisplayed()));
    }
    @Test
    public void passwordFieldDisplayed() {
        onView(withId(R.id.passwordEditText)).check(matches(isDisplayed()));
    }
    @Test
    public void loginButtonDisplayed() {
        onView(withId(R.id.loginButton)).check(matches(isDisplayed()));
    }
    @Test
    public void validLoginTest() {
        onView(withId(R.id.emailEditText))
                .perform(replaceText("test@test.com"));
        onView(withId(R.id.passwordEditText))
                .perform(replaceText("password123"));
        onView(withId(R.id.loginButton))
                .perform(click());
    }
}