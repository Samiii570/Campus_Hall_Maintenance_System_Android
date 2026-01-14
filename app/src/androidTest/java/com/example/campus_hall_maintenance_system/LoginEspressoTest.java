package com.example.campus_hall_maintenance_system;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.rule.ActivityTestRule;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.Espresso;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withEffectiveVisibility;
import static androidx.test.espresso.matcher.ViewMatchers.Visibility;

@RunWith(AndroidJUnit4.class)
public class LoginEspressoTest {
    @Rule
    public ActivityTestRule<LoginActivity> activityRule = new ActivityTestRule<>(LoginActivity.class);

    @Test
    public void loginWithSampleUser_showsNoError() throws InterruptedException {
        Espresso.onView(withId(R.id.etUsername)).perform(ViewActions.typeText("admin"), ViewActions.closeSoftKeyboard());
        Espresso.onView(withId(R.id.etPassword)).perform(ViewActions.typeText("admin123"), ViewActions.closeSoftKeyboard());
        Espresso.onView(withId(R.id.btnLogin)).perform(ViewActions.click());

        // Wait briefly for navigation to occur; ensure error view is not visible
        Thread.sleep(800);
        Espresso.onView(withId(R.id.tvError)).check(matches(withEffectiveVisibility(Visibility.GONE)));
    }
}
