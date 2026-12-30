# My-Vip-Card

My-Vip-Card is a legacy Android app (Java) for a VIP-card / partner-offers service, built as a portfolio project. The codebase includes login and sign-up flows, plan selection and checkout screens, corporate and admin areas, and a bottom-navigation home experience, backed by a REST API defined in `APIs/Api.java` (login, register, coupons, partners, plans, and related endpoints).

## Features (from the code)

- Splash, login, and sign-up screens with SharedPreferences session handling
- Plan selection and checkout-plan screens
- Corporate and admin packages
- Bottom-navigation user home
- API endpoint constants for login, registration, coupons, partners, and plans

## Tech stack

- Java, Android SDK (compile/target SDK 29, min SDK 16)
- Gradle with AndroidX (AppCompat, Material, RecyclerView, CardView, ConstraintLayout)
- Volley for networking, Gson for JSON
- Glide for image loading
- Google Play Services Maps, Location, and Auth; Firebase Messaging
- Package: `com.appzilla.myvipcard`

## Project structure

```text
app/                    Android application module
  src/main/java/        Java source (activities, APIs, adapters, models)
  src/main/res/         Layouts, drawables, and other resources
fixtablelayout-debug/   Additional module included in the project
build.gradle            Top-level build configuration
settings.gradle         Module settings
gradlew / gradlew.bat   Gradle wrapper
```

## Getting started

1. Clone this repository.
2. Open the project in Android Studio.
3. Let Gradle sync and download dependencies (an older Gradle/Android plugin version is used, so a compatible JDK/Android Studio setup may be needed).
4. Run the `app` configuration on an emulator or device.

> Note: This is a legacy/portfolio project from the 2018-2021 era. Backend endpoints referenced in the code may no longer be available, and the project is shared for reference rather than active production use.

## Author

Arun Kumar
