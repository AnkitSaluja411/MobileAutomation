package com.abnamro.apps.referenceandroid;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.abnamro.apps.referenceandroid.pages.MainActivityPage;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

//Author: Ankit Saluja //
//Automation QA        //

@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    private MainActivityPage mainActivityPage;

    @Before
    public void setUp() {
        mainActivityPage = new MainActivityPage();
    }

    @Test
    public void shouldDisplayHelloWorldTextOnLaunch() {
        // TestCase No.1: Test Description:
        // Given app is launched
        // Then Hello World text should be visible on the app home page
        mainActivityPage
                .verifyHelloWorldTextIsDisplayed();
    }

    @Test
    public void shouldDisplayCorrectToolbarTitle() {
        // TestCase No.2: Test Description:
        // Given app is launched
        // Then toolbar title should be ReferenceAndroid
        mainActivityPage
                .verifyToolbarTitleIsDisplayed();
    }

    @Test
    public void fabShouldBeVisibleAndEnabled() {
        // TestCase No.3: Test Description:
        // Verify that the Mail Icon is visible and is enabled
        mainActivityPage
                .verifyFabIsVisibleAndEnabled();
    }

    @Test
    public void shouldShowSnackbarMessageWhenMailIconIsClicked() {
        // TestCase No.4: Test Description:
        // Verify that When the Mail Icon is clicked
        // Then Snackbar message should appear
        mainActivityPage
                .clickFab()
                .verifySnackbarIsDisplayed();
    }

    @Test
    public void shouldDisplaySettingsMenuItem() {
        // TestCase No.5: Test Description:
        // When overflow menu (three-dots) is opened
        // Then Settings option is visible
        mainActivityPage
                .openOverflowMenu()
                .verifySettingsMenuIsDisplayed();
    }

    @Test
    public void snackbarShouldDisappearAfterTimeout() throws InterruptedException {
        // TestCase No.6: Test Description:
        // Verify that after clicking on the "Mail" icon
        // the snackbar message should disappear after 3 seconds
        mainActivityPage
                .clickFab()
                .verifySnackbarIsDisplayed()
                .waitForSnackbarToDismiss(3000)
                .verifySnackbarDoesNotExist();
    }

    @Test
    public void shouldRetainUiStateOnRotation() {
        // TestCase No.7: Test Description:
        // Verify that upon clicking the "Mail" icon and then immediately rotating
        // the device to landscape, the Snackbar: "Replace with your own action"
        // should be visible in the Landscape mode as well.
        //
        // Note Observed bug: The Snackbar disappears immediately after device rotation to landscape.
        mainActivityPage
                .clickFab()
                .verifySnackbarIsDisplayed()
                .rotateToLandscape(activityRule)
                .verifySnackbarIsDisplayed();
    }
}