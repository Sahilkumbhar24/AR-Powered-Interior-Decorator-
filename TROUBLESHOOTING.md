# Troubleshooting Guide (Furniture Store AR App)

This guide documents resolutions for common build, performance, and runtime issues encountered when working with the **AR-Powered Interior Decorator** application.

---

### 1. Build and Compilation Issues

#### 🔴 Gradle Memory / Out Of Memory Errors
*   **Issue**: During compilation (especially when processing heavy assets like the 121MB gaming chair), the build may crash or hang due to insufficient memory.
*   **Solution**:
    1. Increase Gradle heap size by adding or adjusting the following line in `gradle.properties`:
       ```properties
       org.gradle.jvmargs=-Xmx3072m -XX:MaxPermSize=512m -XX:+HeapDumpOnOutOfMemoryError
       ```
    2. Ensure that `android:largeHeap="true"` is present in your `app/src/main/AndroidManifest.xml` under the `<application>` tag to give the running app more memory.

#### 🔴 Java SDK Mismatch
*   **Issue**: Compilation fails due to Java version incompatibilities with the current Gradle configuration.
*   **Solution**: Set the JDK in Android Studio to **JDK 17** (or standard compatibility version matching your current Android Gradle Plugin version) in:
    `File` ➔ `Settings` (or `Preferences` on Mac) ➔ `Build, Execution, Deployment` ➔ `Build Tools` ➔ `Gradle` ➔ `Gradle JDK`.

---

### 2. AR Core & Surface Detection Issues

#### 🔴 AR Planes (Green Grid) Do Not Appear
*   **Issue**: The camera opens, but the app does not detect any flat surfaces, preventing automatic or manual model placement.
*   **Solution**:
    1. **Lighting**: Ensure the area is well-lit. ARCore cannot track surfaces in low light.
    2. **Texture**: ARCore relies on visual feature points. Solid-color surfaces (like plain white tables or glass surfaces) are very difficult to track. Try aiming the camera at textured surfaces (e.g. wood grain, carpets, patterned tiles).
    3. **Device Movement**: Move the device slowly in a gentle circular motion to allow the AR engine to build a spatial map.

#### 🔴 App Crashes When Opening AR Camera
*   **Issue**: The application terminates immediately upon launching the AR viewer or playground.
*   **Solution**:
    1. Ensure your physical device is ARCore-supported. You can find the list of supported devices [here](https://developers.google.com/ar/devices).
    2. Ensure that **Google Play Services for AR** is installed and updated on the target device via the Google Play Store.
    3. Verify that the app has been granted **Camera permissions** in the Android settings.

---

### 3. 3D Model Loading Issues

#### 🔴 3D Viewer is Blank or Shows Error Message
*   **Issue**: The model page opens but the 3D model does not render.
*   **Solution**:
    1. Verify that the `.glb` model file is located directly in `app/src/main/assets/` and the filename matches what is defined in `ProductManager.java`.
    2. Ensure that the model is in binary GLTF format (`.glb`). ASCII format (`.gltf` with separate `.bin` or texture files) is not natively loaded unless all auxiliary assets are correctly packaged inside the GLB.
    3. If you have added a new custom product via the Admin Dashboard, double-check that the filename and scaling factor are correctly configured.
