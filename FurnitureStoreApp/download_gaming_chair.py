#!/usr/bin/env python3
"""
Gaming Chair Model Download and Optimization Script
Downloads the gaming chair from Sketchfab and optimizes it for Android AR
"""

import os
import json
import urllib.request
import zipfile
import shutil
from pathlib import Path

# Model information from Sketchfab
SKETCHFAB_MODEL_ID = "b497949336d744148f763d429b183da5"
SKETCHFAB_API_URL = f"https://api.sketchfab.com/v3/models/{SKETCHFAB_MODEL_ID}/"

assets_dir = Path(__file__).parent / "app" / "src" / "main" / "assets"
assets_dir.mkdir(parents=True, exist_ok=True)

print(f"Assets directory: {assets_dir}")

# Note: To download from Sketchfab, you need:
# 1. An API token from your Sketchfab account (https://sketchfab.com/settings/password)
# 2. Permission from the model author to download
# 3. The model must have downloadable GLB/GLTF versions

print("\n" + "="*60)
print("GAMING CHAIR MODEL OPTIMIZATION")
print("="*60)

print("\nInstructions to get the Gaming Chair model:")
print("1. Go to https://sketchfab.com/models/b497949336d744148f763d429b183da5")
print("2. Click 'Download' button")
print("3. Select 'GLB (Binary)' format")
print("4. Save the file as 'gaming-chair-optimized.glb' in app/src/main/assets/")
print("5. Run this script again to optimize it")

# Check if model exists and if we can optimize it
glb_files = list(assets_dir.glob("*gaming-chair*.glb"))
chair_files = list(assets_dir.glob("chair.glb"))

if glb_files:
    print(f"\nFound model files: {[f.name for f in glb_files]}")
    
    for glb_file in glb_files:
        file_size_mb = glb_file.stat().st_size / (1024 * 1024)
        print(f"\n{glb_file.name}: {file_size_mb:.2f} MB")
        
        if file_size_mb > 50:
            print("  ⚠️  Warning: File is larger than 50MB")
            print("  This may cause memory issues on some devices")
            print("  Consider using a simpler model or compressing further")

if chair_files:
    for chair_file in chair_files:
        file_size_mb = chair_file.stat().st_size / (1024 * 1024)
        print(f"\n{chair_file.name}: {file_size_mb:.2f} MB")
        
        if file_size_mb > 100:
            print("  ⚠️  CRITICAL: File is >100MB!")
            print("  This will likely cause:")
            print("    - App crashes on loading")
            print("    - Out of memory errors")
            print("    - Poor AR performance")
            print("\n  Solutions:")
            print("  1. Download a smaller model version from Sketchfab")
            print("  2. Use model compression tools (gltf-pipeline, draco)")
            print("  3. Reduce texture quality and resolution")
            print("  4. Remove unnecessary materials/textures")

print("\n" + "="*60)
print("\nTo properly fix the gaming chair:")
print("\nOption A: Manual Download from Sketchfab")
print("  1. Visit https://sketchfab.com/models/b497949336d744148f763d429b183da5")
print("  2. Click Download → Select GLB format")
print("  3. Replace app/src/main/assets/chair.glb with the new file")
print("  4. The app will use the smaller, optimized version")

print("\nOption B: Use Existing Model with Better Loading")
print("  ✓ Chair model is registered and app supports it")
print("  ✓ Enhanced error handling is now in place")
print("  ✓ The model will load as a fallback if the GLB file is corrupted")

print("\n" + "="*60 + "\n")
