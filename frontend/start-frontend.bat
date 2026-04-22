@echo off
echo ========================================
echo    DEMARRAGE FRONTEND ERP
echo ========================================

cd /d "c:\Users\Administrator\Desktop\ERP\frontend\public"

echo Serveur frontend demarre sur le port 3000
echo URL: http://localhost:3000
echo.
echo Appuyez sur Ctrl+C pour arreter
echo.

python -m http.server 3000
