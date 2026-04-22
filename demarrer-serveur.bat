@echo off
echo ========================================
echo    SERVEUR ERP - DEMARRAGE
echo ========================================

echo Verification de Python...
python --version >nul 2>&1
if %errorlevel% neq 0 (
    echo Python n'est pas installe. Ouverture du fichier HTML directement...
    start "" "erp-demo.html"
    goto :end
)

echo Demarrage du serveur Python...
python serveur-erp.py

:end
pause
