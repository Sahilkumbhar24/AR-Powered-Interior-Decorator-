# AR-Powered Interior Decorator (Furniture Store App)

A state-of-the-art Android application that brings furniture shopping to life using **Augmented Reality (AR)**. It allows users to browse a catalog of premium furniture products, interact with them in a high-fidelity **3D Model Viewer**, and place them in their physical space in real-time using **ARCore** and **Google Sceneform** with advanced **automatic surface placement**.

---

## 🚀 Key Features

*   **Premium Interactive 3D Viewer**: A dedicated dark-themed screen (matching professional standards like IKEA and Amazon) where users can rotate, scale, and inspect furniture models in high detail before placing them in AR.
*   **Automatic AR Surface Placement**: An advanced AR mode that automatically detects flat surfaces (planes) and immediately places the selected model once detected, bypassing the need for manual taps.
*   **Manual AR Playground**: An interactive sandbox where users can place multiple models (Chairs, Tables, Sofas, Lamps, etc.) manually on detected planes, adjust their sizes via a slider, and switch color variants dynamically.
*   **Admin Dashboard & Management**: A complete administration panel enabling admins to add custom products, specify dimensions (length, breadth, width, height), set model scaling, and inspect 3D models.
*   **User Authentication & Session Management**: Built-in login and registration system with distinct user/admin roles and session persistence.
*   **Robust Offline-First Architecture**: Powered by `SharedPreferences` to manage products and reviews locally, making the app zero-dependency and fully operational offline.

---

## 📂 Repository Structure

The main codebase and assets reside in the `/FurnitureStoreApp` directory:

*   **[FurnitureStoreApp](file:///C:/Users/HP/Downloads/augmented-reality-powered-interior-decorator-master/augmented-reality-powered-interior-decorator-master/FurnitureStoreApp)**: The primary Android Studio project folder.
    -   `app/src/main/assets/`: Contains the `.glb` 3D models (such as `chair.glb`, `sofa.glb`, `table.glb`, etc.).
    -   `app/src/main/java/com/ibm/furniturestore/`: Core Java activities, adapters, models, and utility classes.
*   **CloudantData** & **CloudantJava** *(Legacy / Previous Version)*: Files from the legacy IBM Mobile Foundation & Cloudant database version of the project.

---

## 🛠️ Build and Setup Instructions

### Prerequisites
*   **Android Studio**: Hedgehog or newer recommended.
*   **Android SDK**: API level 26 or above.
*   **ARCore Compatible Device**: A physical Android device that supports ARCore (emulators may not fully support AR camera features).

### Quick Build & Run
To compile and test the app using command-line:
1. Navigate into the main project folder:
   ```bash
   cd FurnitureStoreApp
   ```
2. Build the debug version:
   ```bash
   ./gradlew clean assembleDebug
   ```
3. Install the application on your connected physical device:
   ```bash
   ./gradlew installDebug
   ```

---

## 📱 Testing and Usage Guide

### 1. Credentials
*   **Admin Role**: Use username `admin` and password `admin123`.
*   **Customer Role**: Use username `customer` and password `customer123` (or register a new customer account).

### 2. Testing the 3D Viewer & Auto-Placement
1. Open the app and log in as a **Customer**.
2. Tap any product from the catalog grid (e.g. *Gaming Chair*, *Modern Desk*, etc.).
3. The **3D Viewer** will load the model against a premium dark background. Drag on screen to rotate the object.
4. Tap **"View in your space"**.
5. Move your phone slowly in a well-lit area to scan surrounding floors or tables.
6. Once a flat surface is detected, the 3D model will **automatically place itself** on the plane!
7. Use pinch-to-zoom gestures or the controls to reposition, scale, or rotate the furniture.

### 3. Adding Custom Products (Admin Mode)
1. Log in as an **Admin** using the credentials above.
2. Go to **Product Management** in the Admin Dashboard.
3. Tap **Add Product**.
4. Set the title, description, category, and precise dimensions.
5. Provide a `.glb` model filename (ensure the model file is placed under the project's `assets` directory) and set the custom scaling factor.
6. Save the product, and it will instantly become available in the catalog!

---

## ⚠️ Notes & Performance Troubleshooting
*   **Large Models**: Some high-quality models (such as `chair.glb` which is 121MB) can be large. Ensure your device has sufficient RAM. Large heap support has been enabled in the manifest (`android:largeHeap="true"`) to prevent memory crashes.
*   **AR Detection**: If planes are not appearing, ensure the surface has texturing/details (e.g., wooden floors, carpet, patterned tables) and that the room is well-lit. Move the device slowly in circular motions.
