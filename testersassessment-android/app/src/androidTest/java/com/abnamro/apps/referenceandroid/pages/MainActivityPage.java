package com.abnamro.apps.referenceandroid.pages;

import android.content.pm.ActivityInfo;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.platform.app.InstrumentationRegistry;

import com.abnamro.apps.referenceandroid.R;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.openActionBarOverflowOrOptionsMenu;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.doesNotExist;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isEnabled;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

//Author: Ankit Saluja //
//Automation QA        //

public class MainActivityPage {

    // ─── Element Locators ────────────────────────────────────────────────────────

    private static final String HELLO_WORLD_TEXT   = "Hello World!";
    private static final String TOOLBAR_TITLE_TEXT = "ReferenceAndroid";
    private static final String SNACKBAR_TEXT      = "Replace with your own action";
    private static final String SETTINGS_MENU_TEXT = "Settings";

    // ─── Actions ─────────────────────────────────────────────────────────────────

    public MainActivityPage clickFab() {
        onView(withId(R.id.fab)).perform(click());
        return this;
    }

    public MainActivityPage openOverflowMenu() {
        openActionBarOverflowOrOptionsMenu(
                InstrumentationRegistry.getInstrumentation().getTargetContext()
        );
        return this;
    }

    public MainActivityPage rotateToLandscape(ActivityScenarioRule activityRule) {
        activityRule.getScenario().onActivity(activity ->
                activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE)
        );
        return this;
    }

    public MainActivityPage waitForSnackbarToDismiss(long milliseconds) throws InterruptedException {
        Thread.sleep(milliseconds);
        return this;
    }

    // ─── Assertions ──────────────────────────────────────────────────────────────

    public MainActivityPage verifyHelloWorldTextIsDisplayed() {
        onView(withText(HELLO_WORLD_TEXT))
                .check(matches(isDisplayed()));
        return this;
    }

    public MainActivityPage verifyToolbarTitleIsDisplayed() {
        onView(withText(TOOLBAR_TITLE_TEXT))
                .check(matches(isDisplayed()));
        return this;
    }

    public MainActivityPage verifyFabIsVisibleAndEnabled() {
        onView(withId(R.id.fab))
                .check(matches(isDisplayed()))
                .check(matches(isEnabled()));
        return this;
    }

    public MainActivityPage verifySnackbarIsDisplayed() {
        onView(withText(SNACKBAR_TEXT))
                .check(matches(isDisplayed()));
        return this;
    }

    public MainActivityPage verifySnackbarDoesNotExist() {
        onView(withText(SNACKBAR_TEXT))
                .check(doesNotExist());
        return this;
    }

    public MainActivityPage verifySettingsMenuIsDisplayed() {
        onView(withText(SETTINGS_MENU_TEXT))
                .check(matches(isDisplayed()));
        return this;
    }
}