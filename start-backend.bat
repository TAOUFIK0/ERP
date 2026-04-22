@echo off
echo ========================================
echo    Demarrage du Backend ERP
echo ========================================

cd /d "%~dp0backend"

echo Verification de Java...
java -version
if %errorlevel% neq 0 (
    echo ERREUR: Java n'est pas installe ou pas dans le PATH
    pause
    exit /b 1
)

echo.
echo Installation des dependances Maven...
call mvnw.cmd clean install -DskipTests

if %errorlevel% neq 0 (
    echo ERREUR: Echec de l'installation des dependances
    pause
    exit /b 1
)

echo.
echo Demarrage du serveur Spring Boot...
echo Backend sera disponible sur: http://localhost:8080
echo Documentation API: http://localhost:8080/api/swagger-ui.html
echo.
echo Appuyez sur Ctrl+C pour arreter le serveur
echo.

call mvnw.cmd spring-boot:run
