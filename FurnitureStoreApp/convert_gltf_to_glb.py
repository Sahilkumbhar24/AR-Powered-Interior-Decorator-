#!/usr/bin/env python3
"""
Convert .gltf + .bin + textures to single .glb file
Requires: pip install pygltflib
"""

import os
import sys

try:
    from pygltflib import GLTF2
except ImportError:
    print("ERROR: pygltflib not installed")
    print("Install it with: pip install pygltflib")
    sys.exit(1)

def convert_gltf_to_glb(gltf_path, glb_path):
    """Convert .gltf to .glb format"""
    try:
        print(f"Loading {gltf_path}...")
        gltf = GLTF2().load(gltf_path)
        
        print(f"Converting to GLB format...")
        gltf.convert_images(
            ImageFormat.DATAURI
        )
        
        print(f"Saving to {glb_path}...")
        gltf.save(glb_path)
        
        print(f"✓ Successfully converted to {glb_path}")
        print(f"File size: {os.path.getsize(glb_path) / 1024 / 1024:.2f} MB")
        return True
        
    except Exception as e:
        print(f"✗ Error: {e}")
        return False

if __name__ == "__main__":
    # Convert the gaming chair
    gltf_file = "app/src/main/assets/gaming_chair/scene.gltf"
    glb_file = "app/src/main/assets/chair.glb"
    
    if not os.path.exists(gltf_file):
        print(f"ERROR: {gltf_file} not found!")
        sys.exit(1)
    
    print("=" * 50)
    print("GLTF to GLB Converter")
    print("=" * 50)
    
    success = convert_gltf_to_glb(gltf_file, glb_file)
    
    if success:
        print("\n✓ Conversion complete!")
        print(f"You can now delete the gaming_chair folder")
        print(f"The app will use: {glb_file}")
    else:
        print("\n✗ Conversion failed!")
        print("Try using an online converter:")
        print("https://products.aspose.app/3d/conversion/gltf-to-glb")
