#!/bin/bash
# Create a universal distribution package for all platforms

echo "📦 Creating Universal Distribution Package..."
echo ""

# Build the JAR
./build-jar.sh

# Create package directory
PACKAGE_NAME="LibraryManagement-v1.0-Universal"
rm -rf "$PACKAGE_NAME"
mkdir -p "$PACKAGE_NAME"

echo "📋 Copying files..."

# Copy main files
cp LibraryManagement.jar "$PACKAGE_NAME/"
cp library.db "$PACKAGE_NAME/" 2>/dev/null || echo "Creating empty database..."
cp icon-64.png "$PACKAGE_NAME/"
cp icon.ico "$PACKAGE_NAME/"

# Copy documentation
cp README.md "$PACKAGE_NAME/"
cp USER_GUIDE.md "$PACKAGE_NAME/"
cp DEPLOYMENT.md "$PACKAGE_NAME/"

# Create platform-specific launchers
echo "🖥️  Creating launchers..."

# Windows launcher
cat > "$PACKAGE_NAME/Library-Management.bat" << 'EOF'
@echo off
title Library Management System
echo Starting Library Management System...
start javaw -jar LibraryManagement.jar
EOF

# macOS/Linux launcher
cat > "$PACKAGE_NAME/Library-Management.sh" << 'EOF'
#!/bin/bash
cd "$(dirname "$0")"
java -jar LibraryManagement.jar &
EOF

chmod +x "$PACKAGE_NAME/Library-Management.sh"

# macOS launcher (double-clickable)
cat > "$PACKAGE_NAME/Library-Management.command" << 'EOF'
#!/bin/bash
cd "$(dirname "$0")"
java -jar LibraryManagement.jar
EOF

chmod +x "$PACKAGE_NAME/Library-Management.command"

# Create installation guide
cat > "$PACKAGE_NAME/INSTALL.txt" << 'EOF'
╔══════════════════════════════════════════════════════════════╗
║     Library Management System - Installation Guide          ║
╚══════════════════════════════════════════════════════════════╝

📋 REQUIREMENTS:
   • Java 11 or higher
   • Download from: https://adoptium.net/

🚀 QUICK START:

   Windows:
   --------
   1. Double-click: Library-Management.bat
   
   macOS:
   ------
   1. Double-click: Library-Management.command
   2. If blocked, right-click → Open
   
   Linux:
   ------
   1. Open terminal in this folder
   2. Run: ./Library-Management.sh

📖 DOCUMENTATION:
   • USER_GUIDE.md - How to use the application
   • README.md - Technical information
   • DEPLOYMENT.md - Advanced deployment options

💾 DATABASE:
   • library.db - Your data is stored here
   • Backup this file regularly!

🆘 TROUBLESHOOTING:
   
   Problem: Nothing happens when I run the launcher
   Solution: Install Java from https://adoptium.net/
   
   Problem: "Java not found" error
   Solution: Add Java to your system PATH
   
   Problem: Can't open on macOS
   Solution: Right-click → Open (first time only)

📞 SUPPORT:
   Check USER_GUIDE.md for detailed instructions

═══════════════════════════════════════════════════════════════
EOF

# Create a nice README for the package
cat > "$PACKAGE_NAME/README-FIRST.txt" << 'EOF'
╔══════════════════════════════════════════════════════════════╗
║          📚 Library Management System v1.0                   ║
║                                                              ║
║          Professional Library Management Software            ║
╚══════════════════════════════════════════════════════════════╝

✨ FEATURES:
   ✓ Manage Books (Add, Edit, Delete, Search)
   ✓ Manage Members (Registration, Updates)
   ✓ Issue & Return Books
   ✓ Real-time Dashboard Statistics
   ✓ Cross-platform (Windows, macOS, Linux)

🚀 TO START:
   1. Read INSTALL.txt
   2. Run the launcher for your platform
   3. Check USER_GUIDE.md for instructions

📦 PACKAGE CONTENTS:
   • LibraryManagement.jar - Main application
   • Library-Management.bat - Windows launcher
   • Library-Management.sh - Linux launcher
   • Library-Management.command - macOS launcher
   • library.db - Database file
   • USER_GUIDE.md - User manual
   • README.md - Technical documentation
   • DEPLOYMENT.md - Deployment guide

🎓 PERFECT FOR:
   • College/University Libraries
   • School Libraries
   • Personal Book Collections
   • Small Community Libraries
   • Educational Projects

═══════════════════════════════════════════════════════════════

Thank you for using Library Management System!
EOF

# Create ZIP archive
echo ""
echo "🗜️  Creating ZIP archive..."
zip -r "${PACKAGE_NAME}.zip" "$PACKAGE_NAME"

# Create TAR.GZ for Linux
echo "🗜️  Creating TAR.GZ archive..."
tar -czf "${PACKAGE_NAME}.tar.gz" "$PACKAGE_NAME"

echo ""
echo "✅ Universal package created successfully!"
echo ""
echo "📦 Distribution files:"
echo "   • ${PACKAGE_NAME}.zip (for Windows/macOS)"
echo "   • ${PACKAGE_NAME}.tar.gz (for Linux)"
echo ""
echo "📁 Package directory: ${PACKAGE_NAME}/"
echo ""
echo "🌐 Ready to distribute!"
echo ""
