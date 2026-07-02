import os
from PIL import Image

DRAWABLE_DIR = r"c:\Users\HP\Downloads\augmented-reality-powered-interior-decorator-master\augmented-reality-powered-interior-decorator-master\FurnitureStoreApp\app\src\main\res\drawable"
MAX_WIDTH = 512

def resize_images():
    print(f"Scanning {DRAWABLE_DIR}...")
    for filename in os.listdir(DRAWABLE_DIR):
        if filename.lower().endswith(('.png', '.jpg', '.jpeg')):
            filepath = os.path.join(DRAWABLE_DIR, filename)
            try:
                with Image.open(filepath) as img:
                    width, height = img.size
                    file_size = os.path.getsize(filepath)
                    
                    # Resize if width > MAX_WIDTH or size > 1MB
                    if width > MAX_WIDTH or file_size > 1024 * 1024:
                        print(f"Resizing {filename}: {width}x{height} ({file_size/1024:.1f}KB) -> ", end="")
                        
                        aspect_ratio = height / width
                        new_height = int(MAX_WIDTH * aspect_ratio)
                        
                        img = img.resize((MAX_WIDTH, new_height), Image.Resampling.LANCZOS)
                        img.save(filepath, optimize=True, quality=85)
                        
                        new_size = os.path.getsize(filepath)
                        print(f"{MAX_WIDTH}x{new_height} ({new_size/1024:.1f}KB)")
                    else:
                        print(f"Skipping {filename}: {width}x{height} ({file_size/1024:.1f}KB) - OK")
            except Exception as e:
                print(f"Error processing {filename}: {e}")

if __name__ == "__main__":
    resize_images()
