# 3D Furniture Models Setup Guide

Since Google Poly has been shut down, here are alternative sources for 3D furniture models:

## Free 3D Model Sources:

### 1. Sketchfab (Recommended)
- Website: https://sketchfab.com/
- Search for: "chair", "table", "sofa", "couch"
- Look for models with OBJ or FBX format
- Many free models available under Creative Commons licenses

### 2. Turbosquid
- Website: https://www.turbosquid.com/
- Has free and paid 3D models
- Good selection of furniture models

### 3. Free3D
- Website: https://free3d.com/
- Free 3D models including furniture

### 4. CGTrader
- Website: https://www.cgtrader.com/
- Free and paid models

### 5. Open Game Art
- Website: https://opengameart.org/
- Free models, some furniture available

## Required Models:

You need to download and place the following models in their respective directories:

1. **Chair/** - A chair model (OBJ format)
2. **table/** - A table model (OBJ format)
3. **red_sofa/** - A red sofa/couch model (OBJ format)
4. **black_couch/** - A black couch model (OBJ format)
5. **corner_table/** - A corner table model (OBJ format)

## File Naming Convention:

Rename the downloaded .obj files to match the directory names:
- Chair/Chair.obj
- table/table.obj
- red_sofa/red_sofa.obj
- black_couch/black_couch.obj
- corner_table/corner_table.obj

## Next Steps:

1. Download the models from one of the sources above
2. Extract and rename them as specified
3. Place them in the appropriate directories
4. Open the project in Android Studio
5. Install the Sceneform plugin if not already installed
6. Right-click each .obj file and select "Import Sceneform Asset"
7. This will create .sfb files in the assets/ directory
8. Build and run the app

## Alternative: Create Simple Models

If you can't find suitable models, you can create simple geometric shapes using 3D software like Blender (free) and export as OBJ files.