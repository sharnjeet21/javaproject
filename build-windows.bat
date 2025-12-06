@echo off
echo Building Library Management System for Windows...

REM Compile the project
echo Compiling Java files...
javac -cp sqlite-jdbc-3.42.0.0.jar -d bin src/main/java/com/library/model/*.java src/main/java/com/library/db/*.java src/main/java/com/library/ui/*.java src/main/java/com/library/Main.java

REM Create manifest file
echo Creating manifest...
echo Main-Class: com.library.Main > manifest.txt

REM Create JAR file
echo Creating JAR file...
jar cfm LibraryManagement.jar manifest.txt -C bin . sqlite-jdbc-3.42.0.0.jar

REM Copy SQLite driver into the JAR
echo Packaging SQLite driver...
cd bin
jar xf ../sqlite-jdbc-3.42.0.0.jar
cd ..
jar uf LibraryManagement.jar -C bin org

REM Copy icon files
echo Adding application icons...
copy icon-*.png bin\ 2>nul
jar uf LibraryManagement.jar -C bin icon-64.png 2>nul

REM Create Windows launcher script
echo Creating Windows launcher...
echo @echo off > run-library.bat
echo java -jar LibraryManagement.jar >> run-library.bat

echo.
echo Build complete! 
echo Run the application using: run-library.bat
echo Or double-click: LibraryManagement.jar
pause
