@echo off
echo ========================================
echo    Demarrage du Frontend ERP
echo ========================================

cd /d "%~dp0frontend"

echo Verification de Node.js...
node --version
if %errorlevel% neq 0 (
    echo ERREUR: Node.js n'est pas installe ou pas dans le PATH
    pause
    exit /b 1
)

echo Verification de npm...
npm --version
if %errorlevel% neq 0 (
    echo ERREUR: npm n'est pas disponible
    pause
    exit /b 1
)

echo.
echo Installation des dependances npm...
call npm install

if %errorlevel% neq 0 (
    echo ERREUR: Echec de l'installation des dependances
    pause
    exit /b 1
)

echo.
echo Demarrage du serveur de developpement...
echo Frontend sera disponible sur: http://localhost:3000
echo.
echo Appuyez sur Ctrl+C pour arreter le serveur
echo.

call npm run dev
