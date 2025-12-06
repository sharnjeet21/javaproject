#!/bin/bash
# Universal JAR builder for all platforms

echo "🔨 Building Library Management System JAR..."

# Clean previous builds
rm -rf bin
mkdir -p bin

# Compile
echo "📝 Compiling Java files..."
javac -cp sqlite-jdbc-3.42.0.0.jar -d bin \
    src/main/java/com/library/model/*.java \
    src/main/java/com/library/db/*.java \
    src/main/java/com/library/ui/*.java \
    src/main/java/com/library/Main.java

if [ $? -ne 0 ]; then
    echo "❌ Compilation failed!"
    exit 1
fi

# Create manifest
echo "📄 Creating manifest..."
echo "Main-Class: com.library.Main" > manifest.txt
echo "Class-Path: ." >> manifest.txt

# Extract SQLite JDBC
echo "📦 Extracting SQLite JDBC driver..."
cd bin
jar xf ../sqlite-jdbc-3.42.0.0.jar
cd ..

# Copy icon files to bin
echo "🎨 Adding application icons..."
cp icon-*.png bin/ 2>/dev/null || true

# Create JAR
echo "🎁 Creating executable JAR..."
jar cfm LibraryManagement.jar manifest.txt -C bin .

# Cleanup
rm manifest.txt

echo ""
echo "✅ Build successful!"
echo ""
echo "📱 To run the application:"
echo "   java -jar LibraryManagement.jar"
echo ""
echo "📦 Distribution files created:"
echo "   - LibraryManagement.jar (executable)"
echo ""
