#!/bin/bash
# Create a professional macOS DMG installer

echo "🍎 Creating Professional macOS DMG Installer..."
echo ""

# Build the app first
./build-macos.sh

# Create temporary DMG directory
DMG_DIR="dmg_temp"
rm -rf "$DMG_DIR"
mkdir -p "$DMG_DIR"

# Copy app
echo "📦 Copying application..."
cp -r LibraryManagement.app "$DMG_DIR/"

# Create Applications symlink
echo "🔗 Creating Applications link..."
ln -s /Applications "$DMG_DIR/Applications"

# Copy documentation
echo "📄 Adding documentation..."
cp USER_GUIDE.md "$DMG_DIR/"
cp README.md "$DMG_DIR/"

# Create a nice README for the DMG
cat > "$DMG_DIR/Read Me.txt" << 'EOF'
╔══════════════════════════════════════════════════════════════╗
║          📚 Library Management System v1.0                   ║
║                    for macOS                                 ║
╚══════════════════════════════════════════════════════════════╝

🚀 INSTALLATION:
   1. Drag "LibraryManagement.app" to the Applications folder
   2. Open from Applications or Launchpad
   3. If blocked by Gatekeeper:
      - Right-click the app → Open
      - Click "Open" in the dialog

📋 REQUIREMENTS:
   • macOS 10.13 or later
   • Java 11 or higher (usually pre-installed)
   • If Java is missing: https://adoptium.net/

✨ FEATURES:
   ✓ Manage Books, Members, and Transactions
   ✓ Real-time Dashboard
   ✓ Search Functionality
   ✓ Professional Interface

📖 DOCUMENTATION:
   • USER_GUIDE.md - Complete user manual
   • README.md - Technical information

💾 YOUR DATA:
   Database location: ~/Library/Application Support/LibraryManagement/
   (Created automatically on first run)

═══════════════════════════════════════════════════════════════
EOF

# Create custom DMG background (optional)
mkdir -p "$DMG_DIR/.background"

# Create DS_Store for nice window layout (optional)
echo "🎨 Setting up DMG layout..."

# Create the DMG
DMG_NAME="LibraryManagement-v1.0-macOS"
echo ""
echo "🗜️  Creating DMG file..."

# Remove old DMG if exists
rm -f "${DMG_NAME}.dmg"

# Create DMG with nice settings
hdiutil create -volname "Library Management" \
    -srcfolder "$DMG_DIR" \
    -ov \
    -format UDZO \
    -imagekey zlib-level=9 \
    "${DMG_NAME}.dmg"

# Cleanup
rm -rf "$DMG_DIR"

echo ""
echo "✅ macOS DMG installer created successfully!"
echo ""
echo "📦 File: ${DMG_NAME}.dmg"
echo ""
echo "📤 To distribute:"
echo "   1. Upload the DMG file to your website/cloud"
echo "   2. Users download and double-click to mount"
echo "   3. Users drag app to Applications folder"
echo ""
echo "🔐 For production (optional):"
echo "   - Code sign the app: codesign --deep --force --sign 'Developer ID' LibraryManagement.app"
echo "   - Notarize with Apple: xcrun notarytool submit"
echo ""
