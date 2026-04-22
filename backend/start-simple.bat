@echo off
echo =======================================
echo    DEMARRAGE DU BACKEND ERP
echo =======================================
cd /d "c:\Users\Administrator\Desktop\ERP\backend"

REM Créer les répertoires nécessaires
if not exist "target\classes" mkdir target\classes

REM Télécharger Spring Boot CLI si pas disponible
echo Verification de Spring Boot...

REM Alternative 1: Utiliser un simple serveur Java avec les JAR inclus
echo Tentative de demarrage avec Java...

REM Compiler les sources principales
echo Compilation des sources...
javac -d target/classes -cp "src/main/resources;lib/*" -sourcepath src/main/java src/main/java/com/erp/ErpApplication.java src/main/java/com/erp/controller/*.java src/main/java/com/erp/service/*.java src/main/java/com/erp/repository/*.java src/main/java/com/erp/entity/*.java src/main/java/com/erp/config/*.java src/main/java/com/erp/dto/*.java

REM Copier les ressources
if exist "src/main/resources" xcopy "src\main\resources\*" "target\classes\" /s /y

REM Démarrer l'application
echo Demarrage de l'application ERP...
java -cp "target/classes;lib/*" com.erp.ErpApplication

pause
