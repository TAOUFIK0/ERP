@echo off
echo ========================================
echo    VERIFICATION DOCKER ERP
echo ========================================

echo Status des services Docker:
docker-compose ps

echo.
echo Logs du backend (dernières 20 lignes):
echo ========================================
docker-compose logs --tail=20 erp-backend

echo.
echo Logs du frontend (dernières 10 lignes):
echo ========================================
docker-compose logs --tail=10 erp-frontend

echo.
echo Test de connectivité:
echo ========================================
echo Backend (port 8080):
curl -I http://localhost:8080/api/health 2>nul || echo "Backend non accessible"

echo Frontend (port 3000):
curl -I http://localhost:3000 2>nul || echo "Frontend non accessible"

echo.
echo ========================================
echo Pour redémarrer: docker-compose restart
echo Pour arrêter: docker-compose down
echo Pour voir logs en temps réel: docker-compose logs -f
echo ========================================
pause
