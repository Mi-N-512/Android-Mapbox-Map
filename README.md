<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/images/banner-dark.png">
    <img src="docs/images/banner-light.png" width="820" alt="Mapbox Map: An Android/Kotlin Mapbox demonstration that creates a map view programmatically and positions its initial camera over the United States.">
  </picture>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-3ddc84?logo=android&logoColor=white" alt="Android">
  <img src="https://img.shields.io/badge/Kotlin-7f52ff?logo=kotlin&logoColor=white" alt="Kotlin">
  <img src="https://img.shields.io/badge/Mapbox-6e7681?logo=mapbox&logoColor=white" alt="Mapbox">
</p>

<p align="center">
  <a href="#see-it-in-action">See it in action</a> ·
  <a href="#main-features">Features</a> ·
  <a href="#build-and-run">Build and run</a>
</p>

An Android/Kotlin Mapbox demonstration that creates a map view programmatically and positions its initial camera over the United States.

## See it in action

<table>
  <tr>
    <td align="center" width="100%"><img src="docs/screenshots/map.png" width="240" alt="Map screen: The map view with its scale bar and Mapbox logo, still black because no map was loaded."></td>
  </tr>
  <tr>
    <td align="center"><b>Map screen.</b> The map view with its scale bar and Mapbox logo, still black because no map was loaded.</td>
  </tr>
</table>

<details>
<summary><b>About these pictures</b></summary>

- The pictures come from the real app, running on an Android emulator.
- A Mapbox map needs your own access token. None was used here, so no map tiles are drawn.

</details>

## Main features

- Creates a Mapbox `MapView` without an XML layout.
- Centers the initial camera near longitude -98, latitude 39.5 at zoom level 2.
- Declares coarse and fine location permissions.
- Includes a permission-request helper as a starting point for location features.

The permission helper is not invoked and `getLocation()` is empty, so the current app displays a static interactive map rather than the device’s location.

## Build and run

### Mapbox setup

The original public Mapbox token was removed. Copy `app/mapbox_access_token.example.xml` to `app/src/main/res/values/mapbox_access_token.xml`, replace the placeholder with your own public `pk...` token, and keep the destination file uncommitted.

### Run and test

After adding a token, open the project in Android Studio and run the `app` configuration.

```bash
./gradlew test
```

On Windows, use `gradlew.bat test`. The sanitized source was verified successfully using a placeholder token; live map tiles require a valid token.

<details>
<summary><b>Technical notes</b></summary>

### Technology

- Kotlin
- Mapbox Maps SDK 11
- AndroidX and Jetpack Compose dependencies
- Minimum Android SDK 28; compile/target SDK 35

</details>
