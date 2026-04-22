@echo off
echo ========================================
echo    DEMARRAGE ERP COMPLET AVEC DOCKER
echo ========================================

echo Verification de Docker...
docker --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERREUR: Docker n'est pas installe ou pas demarre
    echo Veuillez installer Docker Desktop et le demarrer
    pause
    exit /b 1
)

echo Arret des conteneurs existants...
docker-compose down

echo Construction et demarrage des services...
docker-compose up --build -d

echo ========================================
echo    SERVICES ERP DEMARRES
echo ========================================

echo Attente du demarrage des services...
timeout /t 30 >nul

echo Verification du statut...
docker-compose ps

echo ========================================
echo 🌐 ACCES AU PROJET ERP COMPLET:
echo ========================================
echo Frontend React: http://localhost:3000
echo Backend Spring Boot: http://localhost:8080
echo Base de donnees Oracle: localhost:1521
echo ========================================
echo
echo Comptes de test:
echo   - Admin: admin / admin123
echo   - Manager: manager / manager123  
echo   - User: user / user123
echo ========================================

echo Ouverture du frontend...
start "" "http://localhost:3000"

echo.
echo Pour arreter les services: docker-compose down
echo Pour voir les logs: docker-compose logs -f
pause
