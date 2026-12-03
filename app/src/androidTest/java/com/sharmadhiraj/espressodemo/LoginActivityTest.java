package com.sharmadhiraj.espressodemo;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.doesNotExist;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.hasErrorText;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static com.sharmadhiraj.espressodemo.Utils.VALID_PASSWORD;
import static com.sharmadhiraj.espressodemo.Utils.VALID_USERNAME;

import android.content.Context;

import androidx.test.espresso.intent.Intents;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.BeforeClass;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
@LargeTest
public class LoginActivityTest {

    @Rule
    public ActivityScenarioRule<LoginActivity> loginActivityActivityTestRule = new ActivityScenarioRule<>(LoginActivity.class);

    @BeforeClass
    public static void setUp() {
        Intents.init();
    }

    @Test
    public void emptyUsername() {
        clickLogin();
        editTextHasError(R.id.edt_username, R.string.txt_empty_username);
    }

    @Test
    public void emptyPassword() {
        enterUsername(VALID_USERNAME);
        clickLogin();
        editTextHasError(R.id.edt_password, R.string.txt_empty_password);
    }

    @Test
    public void invalidUsername() {
        enterUsername("random");
        clickLogin();
        editTextHasError(R.id.edt_username, R.string.txt_invalid_username);
    }

    @Test
    public void invalidPassword() {
        enterUsername(VALID_USERNAME);
        enterPassword("random");
        clickLogin();
        editTextHasError(R.id.edt_password, R.string.txt_invalid_password);
    }

    @Test
    public void validUsernameAndPassword() {
        enterUsername(VALID_USERNAME);
        enterPassword(VALID_PASSWORD);
        clickLogin();
        homeScreenLaunched();
    }

    private void enterUsername(String username) {
        onView(withId(R.id.edt_username))
                .perform(typeText(username), closeSoftKeyboard());
    }

    private void editTextHasError(int editText, int errorString) {
        onView(withId(editText))
                .check(matches(hasErrorText(getString(errorString))));
    }

    private void enterPassword(String password) {
        onView(withId(R.id.edt_password))
                .perform(typeText(password), closeSoftKeyboard());
    }

    private void clickLogin() {
        onView(withId(R.id.btn_login))
                .perform(click());
    }

    private String getString(int id) {
        Context targetContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        return targetContext.getResources().getString(id);
    }

    private void homeScreenLaunched() {
        onView(withText(R.string.txt_welcome_user)).check(matches(isDisplayed()));
        intended(hasComponent(HomeActivity.class.getName()));
        onView(withId(R.id.btn_login)).check(doesNotExist());
    }
}
