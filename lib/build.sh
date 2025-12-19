#!/bin/bash
echo "Building Employee Data Manager..."

# Clean previous build
rm -rf build/

# Create directories
mkdir -p build/classes

# Compile from CORRECT path
javac -d build/classes src/com/employeedata/*.java

# Create JAR
cd build/classes
jar cfe ../EmployeeDataApp.jar com.employeedata.MainApp *
cd ../..

# Desktop shortcut
mkdir -p ~/.local/share/applications
cat > ~/.local/share/applications/employeedata.desktop << EOD
[Desktop Entry]
Version=1.0
Type=Application
Name=Employee Data Manager
Comment=Spreadsheet employee data manager
Exec=java -jar $HOME/EmployeeDataApp/build/EmployeeDataApp.jar
Icon=applications-office
Terminal=false
Categories=Office;
EOD

echo "✅ Build complete!"
echo "Run with: java -jar build/EmployeeDataApp.jar"
