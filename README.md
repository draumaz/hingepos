# Hinge

A ~90 KB Android app for the Surface Duo that displays the hinge angle from
`Sensor.TYPE_HINGE_ANGLE` (sensor type 36) as a floating point number, in
degrees, to 4 decimal places, on a fullscreen black screen.

- Single `Activity`, plain Java/Android framework views, no AndroidX/Kotlin dependencies.
- Keeps the screen on and hides system bars.
- Reads the sensor at `SENSOR_DELAY_FASTEST`; shows `--` until the first event,
  or `no hinge sensor` if the device doesn't expose one.

## Build & install

```sh
./gradlew clean assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n xyz.draumaz.hingepos/.MainActivity
```
