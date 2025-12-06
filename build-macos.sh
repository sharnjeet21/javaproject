#!/bin/bash
echo "Building Library Management System for macOS..."

# Compile the project
echo "Compiling Java files..."
javac -cp sqlite-jdbc-3.42.0.0.jar -d bin src/main/java/com/library/model/*.java src/main/java/com/library/db/*.java src/main/java/com/library/ui/*.java src/main/java/com/library/Main.java

# Create manifest file
echo "Creating manifest..."
echo "Main-Class: com.library.Main" > manifest.txt

# Create JAR file with dependencies
echo "Creating executable JAR..."
jar cfm LibraryManagement.jar manifest.txt -C bin .

# Extract and add SQLite JDBC driver
echo "Packaging SQLite driver..."
cd bin
jar xf ../sqlite-jdbc-3.42.0.0.jar
cd ..
jar uf LibraryManagement.jar -C bin org

# Copy icon files
echo "Adding icons..."
cp icon-*.png bin/ 2>/dev/null || true

# Create macOS launcher script
echo "Creating macOS launcher..."
cat > run-library.command << 'EOF'
#!/bin/bash
cd "$(dirname "$0")"
java -jar LibraryManagement.jar
EOF

chmod +x run-library.command

# Create macOS app bundle (optional)
echo "Creating macOS app bundle..."
mkdir -p LibraryManagement.app/Contents/MacOS
mkdir -p LibraryManagement.app/Contents/Resources

# Copy icon if exists
if [ -f "icon.icns" ]; then
    cp icon.icns LibraryManagement.app/Contents/Resources/
fi

# Create Info.plist
cat > LibraryManagement.app/Contents/Info.plist << 'EOF'
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0">
<dict>
    <key>CFBundleExecutable</key>
    <string>LibraryManagement</string>
    <key>CFBundleIconFile</key>
    <string>icon.icns</string>
    <key>CFBundleIdentifier</key>
    <string>com.library.management</string>
    <key>CFBundleName</key>
    <string>Library Management</string>
    <key>CFBundlePackageType</key>
    <string>APPL</string>
    <key>CFBundleShortVersionString</key>
    <string>1.0</string>
    <key>CFBundleVersion</key>
    <string>1</string>
</dict>
</plist>
EOF

# Create launcher script for app bundle
cat > LibraryManagement.app/Contents/MacOS/LibraryManagement << 'EOF'
#!/bin/bash
cd "$(dirname "$0")/../Resources"
java -jar LibraryManagement.jar
EOF

chmod +x LibraryManagement.app/Contents/MacOS/LibraryManagement

# Copy JAR to Resources
cp LibraryManagement.jar LibraryManagement.app/Contents/Resources/

echo ""
echo "Build complete!"
echo "Run options:"
echo "1. Double-click: run-library.command"
echo "2. Double-click: LibraryManagement.app"
echo "3. Terminal: java -jar LibraryManagement.jar"
