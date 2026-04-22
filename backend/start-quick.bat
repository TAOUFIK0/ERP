@echo off
echo ========================================
echo    DEMARRAGE RAPIDE ERP SERVEUR
echo ========================================

cd /d "c:\Users\Administrator\Desktop\ERP\backend"

REM Créer le répertoire de compilation
if not exist "compiled" mkdir compiled

REM Compiler le serveur simple
echo Compilation du serveur simple...
javac -d compiled src/main/java/com/erp/simple/SimpleERPServer.java

if %ERRORLEVEL% NEQ 0 (
    echo ERREUR: La compilation a echoue
    pause
    exit /b 1
)

echo Compilation reussie!

REM Démarrer le serveur
echo Demarrage du serveur ERP...
echo.
java -cp compiled com.erp.simple.SimpleERPServer

pause
