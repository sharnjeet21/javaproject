@echo off
echo Creating Windows Installer for Library Management System
echo.

REM Build the JAR first
echo Building JAR file...
call build-windows.bat

REM Create distribution directory
echo Creating distribution directory...
if exist dist rmdir /s /q dist
mkdir dist\input
mkdir dist\output

REM Copy files
copy LibraryManagement.jar dist\input\
copy icon.ico dist\input\
copy library.db dist\input\ 2>nul
copy USER_GUIDE.md dist\input\ 2>nul

REM Check for jpackage (Java 14+)
java -version 2>&1 | findstr /R "14\. 15\. 16\. 17\. 18\. 19\. 20\. 21\. 22\. 23\. 24\." >nul
if %errorlevel% equ 0 (
    echo Using jpackage to create Windows installer...
    jpackage ^
        --input dist\input ^
        --name "Library Management" ^
        --main-jar LibraryManagement.jar ^
        --main-class com.library.Main ^
        --type exe ^
        --icon icon.ico ^
        --app-version 1.0 ^
        --vendor "Library Management System" ^
        --description "Professional Library Management System" ^
        --win-dir-chooser ^
        --win-menu ^
        --win-shortcut ^
        --dest dist\output
    
    echo.
    echo Installer created: dist\output\Library Management-1.0.exe
) else (
    echo Java 14+ not found. Creating portable package instead...
    
    REM Create portable package
    mkdir dist\LibraryManagement-Portable
    copy LibraryManagement.jar dist\LibraryManagement-Portable\
    copy icon.ico dist\LibraryManagement-Portable\
    copy library.db dist\LibraryManagement-Portable\ 2>nul
    copy USER_GUIDE.md dist\LibraryManagement-Portable\ 2>nul
    copy README.md dist\LibraryManagement-Portable\ 2>nul
    
    REM Create launcher
    echo @echo off > dist\LibraryManagement-Portable\Library-Management.bat
    echo start javaw -jar LibraryManagement.jar >> dist\LibraryManagement-Portable\Library-Management.bat
    
    REM Create README
    echo Library Management System - Portable Edition > dist\LibraryManagement-Portable\START_HERE.txt
    echo. >> dist\LibraryManagement-Portable\START_HERE.txt
    echo Double-click: Library-Management.bat to run >> dist\LibraryManagement-Portable\START_HERE.txt
    echo. >> dist\LibraryManagement-Portable\START_HERE.txt
    echo Requirements: Java 11 or higher >> dist\LibraryManagement-Portable\START_HERE.txt
    echo Download Java from: https://adoptium.net/ >> dist\LibraryManagement-Portable\START_HERE.txt
    
    echo.
    echo Portable package created: dist\LibraryManagement-Portable\
    echo.
    echo To create a proper installer, install Java 14+ and run this script again.
)

echo.
echo Done!
pause
