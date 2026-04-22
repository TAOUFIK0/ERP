@echo off
echo Demarrage du backend ERP...
cd /d "%~dp0"

REM Compiler le projet
echo Compilation du projet...
javac -d target/classes -cp "src/main/java;lib/*" src/main/java/com/erp/*.java src/main/java/com/erp/controller/*.java src/main/java/com/erp/service/*.java src/main/java/com/erp/repository/*.java src/main/java/com/erp/entity/*.java src/main/java/com/erp/config/*.java src/main/java/com/erp/dto/*.java

REM Creer le repertoire target s'il n'existe pas
if not exist "target\classes" mkdir target\classes

REM Demarrer l'application Spring Boot
echo Demarrage de Spring Boot...
java -jar target/*.jar

pause
