@echo off
echo -----------------------------
echo Compiling Java source files...
javac -d bin -cp "lib\mysql-connector-j-9.3.0.jar;lib\jbcrypt-0.4.jar" src\gui\*.java

echo -----------------------------
echo Running the application...
java -cp "bin;lib/mysql-connector-j-9.3.0.jar;lib/jbcrypt-0.4.jar" gui.MainFrame
echo -----------------------------
pause
