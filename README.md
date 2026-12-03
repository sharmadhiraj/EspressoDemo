# Espresso Demo

A tiny Android login app with Espresso UI tests, to learn the basics: type into fields, click, check
errors, check navigation.

<img src="docs/demo.gif" alt="Login screen showing empty and invalid errors, then the Home screen after valid credentials" width="240" />

The app has a Login screen and a Home screen. Valid credentials are `admin` / `12345`.

## The tests

`LoginActivityTest` covers each login outcome:

| Test                       | Does                                 | Checks                      |
|----------------------------|--------------------------------------|-----------------------------|
| `emptyUsername`            | taps Login                           | username error              |
| `emptyPassword`            | enters username, taps Login          | password error              |
| `invalidUsername`          | enters a wrong username              | "invalid" error on username |
| `invalidPassword`          | enters username and a wrong password | "invalid" error on password |
| `validUsernameAndPassword` | enters `admin` / `12345`             | Home opens, Login is gone   |

```
onView(withId(R.id.edt_username)).perform(typeText("admin"), closeSoftKeyboard());
onView(withId(R.id.btn_login)).perform(click());
onView(withId(R.id.edt_password)).check(matches(hasErrorText("Password is empty!")));
```

## Run

Needs JDK 17+, Android SDK 37 and a device or emulator.

```sh
./gradlew connectedDebugAndroidTest
```

## Cheat sheet

![Espresso Cheat Sheet](https://cdn-images-1.medium.com/max/1000/1*QMdbk0jkdlqxNH9GrZyqlQ.png)
