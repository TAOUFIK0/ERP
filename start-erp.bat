@echo off
echo ========================================
echo    Demarrage complet du Systeme ERP
echo ========================================

echo Verification des prerequis...

echo Verification de Java...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERREUR: Java n'est pas installe
    echo Veuillez installer Java 17 ou superieur
    pause
    exit /b 1
)

echo Verification de Node.js...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERREUR: Node.js n'est pas installe
    echo Veuillez installer Node.js 18 ou superieur
    pause
    exit /b 1
)

echo Verification de Docker...
docker --version >nul 2>&1
if %errorlevel% neq 0 (
    echo AVERTISSEMENT: Docker n'est pas installe
    echo Vous devrez configurer Oracle Database manuellement
)

echo.
echo Choisissez le mode de demarrage:
echo 1. Docker Compose (Recommande - tout en un)
echo 2. Manuel (Backend + Frontend separes)
echo 3. Backend seulement
echo 4. Frontend seulement
echo.

set /p choice="Votre choix (1-4): "

if "%choice%"=="1" goto docker
if "%choice%"=="2" goto manual
if "%choice%"=="3" goto backend
if "%choice%"=="4" goto frontend

echo Choix invalide
pause
exit /b 1

:docker
echo.
echo Demarrage avec Docker Compose...
docker-compose up -d
if %errorlevel% equ 0 (
    echo.
    echo ✅ Systeme demarre avec succes!
    echo 🌐 Frontend: http://localhost:3000
    echo 🔧 Backend: http://localhost:8080
    echo 📚 API Docs: http://localhost:8080/api/swagger-ui.html
    echo.
    echo Comptes par defaut:
    echo   Admin: admin / admin123
    echo   Manager: manager / manager123
    echo   User: user / user123
) else (
    echo ERREUR: Echec du demarrage Docker
)
pause
exit /b 0

:manual
echo.
echo Demarrage manuel...
echo Demarrage du backend en arriere-plan...
start "ERP Backend" cmd /c "start-backend.bat"
timeout /t 10
echo Demarrage du frontend...
start "ERP Frontend" cmd /c "start-frontend.bat"
echo.
echo ✅ Les deux services sont en cours de demarrage
echo ⏳ Attendez quelques secondes que tout soit pret
pause
exit /b 0

:backend
echo.
echo Demarrage du backend uniquement...
call start-backend.bat
exit /b 0

:frontend
echo.
echo Demarrage du frontend uniquement...
call start-frontend.bat
exit /b 0
