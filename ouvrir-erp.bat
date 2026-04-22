@echo off
echo ========================================
echo    OUVERTURE DU SITE ERP
echo ========================================

echo Verification du serveur...
netstat -an | findstr ":8080" >nul
if %errorlevel% neq 0 (
    echo Demarrage du serveur HTTP...
    start "Serveur ERP" python -m http.server 8080
    timeout /t 3 >nul
)

echo Ouverture du site ERP...
start "" "http://localhost:8080/erp-demo.html"
@echo off
echo ========================================
echo    DEMARRAGE DU VRAI PROJET ERP
echo ========================================

echo Choix disponibles:
echo 1. Docker (projet complet)
echo 2. Maven Wrapper (backend seul)
echo 3. Demo HTML (actuel)

set /p choix="Votre choix (1-3): "

if "%choix%"=="1" (
    echo Demarrage avec Docker...
    docker-compose up --build
) else if "%choix%"=="2" (
    echo Demarrage avec Maven...
    cd backend
    ./mvnw spring-boot:run -Dspring.profiles.active=h2
) else (
    echo Ouverture de la demo HTML...
    call ouvrir-erp.bat
)

pause@echo off
echo ========================================
echo    DEMARRAGE DU VRAI PROJET ERP
echo ========================================

echo Choix disponibles:
echo 1. Docker (projet complet)
echo 2. Maven Wrapper (backend seul)
echo 3. Demo HTML (actuel)

set /p choix="Votre choix (1-3): "

if "%choix%"=="1" (
    echo Demarrage avec Docker...
    docker-compose up --build
) else if "%choix%"=="2" (
    echo Demarrage avec Maven...
    cd backend
    ./mvnw spring-boot:run -Dspring.profiles.active=h2
) else (
    echo Ouverture de la demo HTML...
    call ouvrir-erp.bat
)

pause
echo ========================================
echo Site ERP ouvert sur http://localhost:8080/erp-demo.html
echo Comptes de test :
echo   - Admin: admin / admin123
echo   - Manager: manager / manager123  
echo   - User: user / user123
echo ========================================
pause
