#!/bin/bash
# Create professional installers for Library Management System

echo "🚀 Creating Professional Installers..."
echo ""

# Check Java version
JAVA_VERSION=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}' | cut -d'.' -f1)
if [ "$JAVA_VERSION" -lt 14 ]; then
    echo "⚠️  Warning: jpackage requires Java 14+. Current version: $JAVA_VERSION"
    echo "   Falling back to manual installer creation..."
    USE_JPACKAGE=false
else
    echo "✅ Java $JAVA_VERSION detected - using jpackage"
    USE_JPACKAGE=true
fi

# Build the JAR first
echo ""
echo "📦 Building JAR file..."
./build-jar.sh

# Create distribution directory
echo ""
echo "📁 Creating distribution directory..."
rm -rf dist
mkdir -p dist/input

# Copy files to distribution
cp LibraryManagement.jar dist/input/
cp icon-*.png dist/input/
cp library.db dist/input/ 2>/dev/null || echo "No sample database found"

# macOS Installer
echo ""
echo "🍎 Creating macOS Application..."

if [ "$USE_JPACKAGE" = true ]; then
    # Use jpackage for macOS
    jpackage \
        --input dist/input \
        --name "Library Management" \
        --main-jar LibraryManagement.jar \
        --main-class com.library.Main \
        --type dmg \
        --icon icon.icns \
        --app-version 1.0 \
        --vendor "Library Management System" \
        --description "Professional Library Management System" \
        --mac-package-name "LibraryManagement" \
        --dest dist/
    
    echo "✅ macOS DMG installer created: dist/Library Management-1.0.dmg"
else
    # Manual macOS app creation
    ./build-macos.sh
    
    # Create DMG manually
    echo "Creating DMG..."
    mkdir -p dist/dmg
    cp -r LibraryManagement.app dist/dmg/
    cp USER_GUIDE.md dist/dmg/
    
    # Create symbolic link to Applications
    ln -s /Applications dist/dmg/Applications
    
    # Create DMG
    hdiutil create -volname "Library Management" -srcfolder dist/dmg -ov -format UDZO dist/LibraryManagement-1.0.dmg
    
    echo "✅ macOS DMG created: dist/LibraryManagement-1.0.dmg"
fi

echo ""
echo "✅ Installer creation complete!"
echo ""
echo "📦 Distribution files:"
ls -lh dist/*.dmg 2>/dev/null || echo "   No DMG files created"
echo ""
echo "📝 To distribute:"
echo "   - macOS: Share the .dmg file"
echo "   - Windows: Run create-windows-installer.bat on Windows"
echo ""
