# Deployment Guide - Library Management System

## 📦 Building Executable Applications

### Windows Deployment

#### Option 1: JAR File (Recommended)
1. Run the build script:
   ```cmd
   build-windows.bat
   ```

2. This creates:
   - `LibraryManagement.jar` - Executable JAR file
   - `run-library.bat` - Windows launcher script

3. **To run:**
   - Double-click `LibraryManagement.jar` (requires Java installed)
   - Or double-click `run-library.bat`

#### Option 2: Native Windows EXE (Using jpackage - Java 14+)
```cmd
jpackage --input . --name "Library Management" --main-jar LibraryManagement.jar --main-class com.library.Main --type exe --icon icon.ico --win-menu --win-shortcut
```

**Requirements:**
- Java JDK 14 or higher
- WiX Toolset (for MSI installer)

---

### macOS Deployment

#### Option 1: JAR File
1. Make the build script executable:
   ```bash
   chmod +x build-macos.sh
   ```

2. Run the build script:
   ```bash
   ./build-macos.sh
   ```

3. This creates:
   - `LibraryManagement.jar` - Executable JAR
   - `run-library.command` - macOS launcher
   - `LibraryManagement.app` - macOS application bundle

4. **To run:**
   - Double-click `LibraryManagement.app`
   - Or double-click `run-library.command`

#### Option 2: Native macOS App (Using jpackage - Java 14+)
```bash
jpackage --input . --name "Library Management" --main-jar LibraryManagement.jar --main-class com.library.Main --type dmg --icon icon.icns --mac-package-name "Library Management"
```

**Requirements:**
- Java JDK 14 or higher
- Xcode Command Line Tools

---

### Linux Deployment

#### Build and Run
```bash
# Compile
javac -cp sqlite-jdbc-3.42.0.0.jar -d bin src/main/java/com/library/**/*.java

# Create JAR
jar cfm LibraryManagement.jar manifest.txt -C bin .

# Run
java -jar LibraryManagement.jar
```

#### Create .deb package (Ubuntu/Debian)
```bash
jpackage --input . --name library-management --main-jar LibraryManagement.jar --main-class com.library.Main --type deb
```

---

## 📱 Android Deployment

**Note:** This Java Swing application cannot run directly on Android. You need to rebuild it as a native Android app.

### Option 1: Rebuild as Native Android App
Create a new Android project using:
- **Android Studio**
- **Kotlin/Java** for Android
- **Room Database** (instead of SQLite JDBC)
- **Material Design** components (instead of Swing)

### Option 2: Use Cross-Platform Framework
Rebuild using:
- **Flutter** (Dart language)
- **React Native** (JavaScript)
- **Xamarin** (C#)

### Option 3: Web-Based Solution (Recommended for Multi-Platform)
Convert to a web application:
- **Backend:** Spring Boot (Java) or Node.js
- **Frontend:** React, Vue, or Angular
- **Database:** MySQL, PostgreSQL, or SQLite
- **Deploy:** Can be accessed from any device with a browser

---

## 🌐 Web Application Alternative

For true cross-platform support (Windows, macOS, Linux, Android, iOS), consider converting to a web app:

### Technology Stack:
- **Backend:** Spring Boot (Java)
- **Frontend:** React or Vue.js
- **Database:** PostgreSQL or MySQL
- **Deployment:** Docker + Cloud (AWS, Heroku, DigitalOcean)

### Benefits:
- ✅ Works on all platforms (desktop, mobile, tablet)
- ✅ No installation required
- ✅ Centralized data
- ✅ Easy updates
- ✅ Multi-user support

---

## 📋 Distribution Checklist

### For Windows:
- [ ] Build JAR file
- [ ] Test on Windows 10/11
- [ ] Include Java installer link in README
- [ ] Create installer using jpackage or Inno Setup
- [ ] Sign the executable (optional, for trusted distribution)

### For macOS:
- [ ] Build .app bundle
- [ ] Test on macOS 10.15+
- [ ] Code sign the app (required for macOS Catalina+)
- [ ] Notarize the app (for Gatekeeper)
- [ ] Create DMG installer

### For Android:
- [ ] Rebuild as native Android app
- [ ] Test on Android 8.0+
- [ ] Create APK/AAB
- [ ] Publish to Google Play Store

---

## 🔧 Prerequisites for Users

### Windows/macOS/Linux:
- **Java Runtime Environment (JRE) 11 or higher**
- Download from: https://adoptium.net/

### Android:
- **Android 8.0 (API 26) or higher**

---

## 📦 Quick Distribution Package

### Create a distribution folder:
```
LibraryManagement-v1.0/
├── LibraryManagement.jar
├── run-library.bat (Windows)
├── run-library.command (macOS)
├── run-library.sh (Linux)
├── sqlite-jdbc-3.42.0.0.jar
├── README.md
├── USER_GUIDE.md
└── library.db (sample database)
```

### Compress and distribute:
- **Windows:** Create ZIP file
- **macOS:** Create DMG file
- **Linux:** Create tar.gz file

---

## 🚀 Cloud Deployment (Optional)

Deploy as a web service:
1. Convert to Spring Boot web application
2. Deploy to cloud platform:
   - **Heroku** (Free tier available)
   - **AWS Elastic Beanstalk**
   - **Google Cloud Platform**
   - **DigitalOcean**

---

## 📞 Support

For deployment issues:
1. Ensure Java is installed: `java -version`
2. Check Java version is 11 or higher
3. Verify JAR file is not corrupted
4. Check database file permissions

---

## 🔐 Security Notes

Before production deployment:
- [ ] Add user authentication
- [ ] Implement role-based access control
- [ ] Encrypt sensitive data
- [ ] Add database backup functionality
- [ ] Implement audit logging
- [ ] Use HTTPS for web deployment

---

## 📝 License

This application is provided for educational purposes.
