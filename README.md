# Android Mapbox Map

An Android/Kotlin Mapbox demonstration that creates a map view programmatically and positions its initial camera over the United States.

## What it does

- Creates a Mapbox `MapView` without an XML layout.
- Centers the initial camera near longitude -98, latitude 39.5 at zoom level 2.
- Declares coarse and fine location permissions.
- Includes a permission-request helper as a starting point for location features.

The permission helper is not invoked and `getLocation()` is empty, so the current app displays a static interactive map rather than the device’s location.

## Technology

- Kotlin
- Mapbox Maps SDK 11
- AndroidX and Jetpack Compose dependencies
- Minimum Android SDK 28; compile/target SDK 35

## Mapbox setup

The original public Mapbox token was removed. Copy `app/mapbox_access_token.example.xml` to `app/src/main/res/values/mapbox_access_token.xml`, replace the placeholder with your own public `pk...` token, and keep the destination file uncommitted.

## Run and test

After adding a token, open the project in Android Studio and run the `app` configuration.

```bash
./gradlew test
```

On Windows, use `gradlew.bat test`. The sanitized source was verified successfully using a placeholder token; live map tiles require a valid token.
