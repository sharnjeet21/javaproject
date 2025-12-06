#!/usr/bin/env python3
"""
Create a simple library icon for the application
Requires: pip install pillow
"""

try:
    from PIL import Image, ImageDraw, ImageFont
    import os
except ImportError:
    print("Installing required package...")
    os.system("pip3 install pillow")
    from PIL import Image, ImageDraw, ImageFont

def create_library_icon():
    # Create different sizes for different platforms
    sizes = [16, 32, 48, 64, 128, 256, 512]
    
    for size in sizes:
        # Create image with transparent background
        img = Image.new('RGBA', (size, size), (0, 0, 0, 0))
        draw = ImageDraw.Draw(img)
        
        # Colors
        book_color = (41, 128, 185)  # Blue
        accent_color = (52, 152, 219)  # Light blue
        
        # Scale factors
        scale = size / 64.0
        
        # Draw book shape
        book_width = int(40 * scale)
        book_height = int(50 * scale)
        book_x = (size - book_width) // 2
        book_y = (size - book_height) // 2
        
        # Book spine (left side)
        spine_width = int(8 * scale)
        draw.rectangle(
            [book_x, book_y, book_x + spine_width, book_y + book_height],
            fill=book_color
        )
        
        # Book pages (right side)
        draw.rectangle(
            [book_x + spine_width, book_y, book_x + book_width, book_y + book_height],
            fill=accent_color
        )
        
        # Add page lines
        line_spacing = int(8 * scale)
        for i in range(3):
            y = book_y + int(15 * scale) + (i * line_spacing)
            draw.line(
                [book_x + spine_width + int(5 * scale), y, 
                 book_x + book_width - int(5 * scale), y],
                fill=(255, 255, 255, 200),
                width=max(1, int(2 * scale))
            )
        
        # Save PNG
        img.save(f'icon-{size}.png', 'PNG')
        print(f"Created icon-{size}.png")
    
    # Create ICO file for Windows (multiple sizes in one file)
    print("\nCreating Windows ICO file...")
    icons = [Image.open(f'icon-{size}.png') for size in [16, 32, 48, 256]]
    icons[0].save('icon.ico', format='ICO', sizes=[(16,16), (32,32), (48,48), (256,256)])
    print("Created icon.ico")
    
    # Create ICNS for macOS
    print("\nTo create macOS ICNS file, run:")
    print("mkdir icon.iconset")
    print("cp icon-16.png icon.iconset/icon_16x16.png")
    print("cp icon-32.png icon.iconset/icon_16x16@2x.png")
    print("cp icon-32.png icon.iconset/icon_32x32.png")
    print("cp icon-64.png icon.iconset/icon_32x32@2x.png")
    print("cp icon-128.png icon.iconset/icon_128x128.png")
    print("cp icon-256.png icon.iconset/icon_128x128@2x.png")
    print("cp icon-256.png icon.iconset/icon_256x256.png")
    print("cp icon-512.png icon.iconset/icon_256x256@2x.png")
    print("cp icon-512.png icon.iconset/icon_512x512.png")
    print("iconutil -c icns icon.iconset")
    
    print("\n✅ Icon files created successfully!")
    print("Files: icon.ico (Windows), icon-*.png (all platforms)")

if __name__ == "__main__":
    create_library_icon()
