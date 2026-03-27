package com.abnamro.apps.referenceandroid;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.openActionBarOverflowOrOptionsMenu;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.doesNotExist;
import static androidx.test.espresso.matcher.ViewMatchers.isEnabled;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import android.content.pm.ActivityInfo;

//Author: Ankit Saluja //
//Automation QA        //

@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    // Helper method
    private void openOverflowMenu() {
        openActionBarOverflowOrOptionsMenu(
                InstrumentationRegistry.getInstrumentation().getTargetContext()
        );
    }

    @Test
    public void shouldDisplayHelloWorldTextOnLaunch() {

//        TestCase No.1: Test Description:
        // Given app is launched
        // Then Hello World text should be visible on the app home page
        onView(withText("Hello World!"))
                .check(matches(isDisplayed()));
    }

    @Test
    public void shouldDisplayCorrectToolbarTitle() {
        //TestCase No.2: Test Description:
        // Given app is launched
        // Then toolbar title should be ReferenceAndroid
        onView(withText("ReferenceAndroid"))
                .check(matches(isDisplayed()));
    }

    @Test
    public void fabShouldBeVisibleAndEnabled() {
        // TestCase No.3: Test Description:
        // Verify that the Mail Icon is visible and is enabled
        onView(withId(R.id.fab))
                .check(matches(isDisplayed()))
                .check(matches(isEnabled()));
    }

    @Test
    public void shouldShowSnackbarMessageWhenMailIconIsClicked() {

        // TestCase No.4: Test Description:
        // Verify that When the Mail Icon is clicked
        onView(withId(R.id.fab)).perform(click());

        // Then Snackbar message should appear
        onView(withText("Replace with your own action"))
                .check(matches(isDisplayed()));
    }

    @Test
    public void shouldDisplaySettingsMenuItem() {

        // TestCase No.5: Test Description:
        // When overflow menu (three-dots) is opened
        openOverflowMenu();

        // Then Settings option is visible
        onView(withText("Settings"))
                .check(matches(isDisplayed()));
    }

    @Test
    public void snackbarShouldDisappearAfterTimeout() throws InterruptedException {

        //TestCase No.6: Test Description:
        //Verify that after clicking on the "Mail" icon the snackbar message should disappear after 3 seconds

        // Clicking on the Mail Icon
        onView(withId(R.id.fab)).perform(click());
        onView(withText("Replace with your own action"))
                .check(matches(isDisplayed()));

        // Wait for Snackbar to auto-dismiss
        Thread.sleep(3000); // adjust based on duration
        onView(withText("Replace with your own action"))
                .check(doesNotExist());
    }

    @Test
    public void shouldRetainUiStateOnRotation() {

        // TestCase No.7: Test Description:
        // Verify that upon clicking the "Mail" icon and then immediately rotating
//        the device to landscape, the Snackbar: "Replace with your own action"
//        should be visible in the Landscape mode as well.

        // Click on the Mail icon
        onView(withId(R.id.fab)).perform(click());

        // Rotate the device
//        InstrumentationRegistry.getInstrumentation().getUiAutomation()
//                .executeShellCommand("settings put system user_rotation 1"); // landscape

        // Rotate the activity to landscape
        activityRule.getScenario().onActivity(activity ->
                activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE)
        );

        // Verify Snackbar is visible
        onView(withText("Replace with your own action"))
                .check(matches(isDisplayed()));

        // Note Observed bug at this point: The Snackbar: "Replace with your own action"
//        disappears immediately after device rotation to landscape.
    }
}