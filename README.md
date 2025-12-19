# EmployeeDataApp

EmployeeDataApp is a Java Swing desktop application for managing employee data in a spreadsheet-style interface.

---

## Install and Run on Linux

1. Install Java

   On Debian / Ubuntu / Kali / Linux Mint:

sudo apt update
sudo apt install -y default-jre

text

`default-jre` is enough to run `.jar` files.

If you also want to build the project from source, install a JDK:

sudo apt install -y default-jdk

text

Optionally install a specific OpenJDK version, for example:

OpenJDK 11
sudo apt install -y openjdk-11-jdk

OpenJDK 8
sudo apt install -y openjdk-8-jdk

text

Verify Java is installed:

java -version

text

2. Clone the repository

https://github.com/shaaiir/employeedata_app.git
cd EmployeeDataApp-CTF

text

Replace `<YOUR_USER>` with your GitHub username.

3. Build the application (optional if JAR already exists)

If `build/EmployeeDataApp.jar` is not present or you want to rebuild:

chmod +x lib/build.sh
./lib/build.sh

text

This compiles the Java sources and creates `build/EmployeeDataApp.jar`.

4. Run the application

From the project root:

java -jar build/EmployeeDataApp.jar

text
undefined
