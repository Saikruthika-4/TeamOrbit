@echo off
echo ==================================================
echo   Starting TeamOrbit (Backend + Frontend)
echo ==================================================
echo.

echo Starting backend in a new window...
start "Backend" cmd /k "cd backend && run-backend.bat"

echo Starting frontend in a new window...
start "Frontend" cmd /k "cd frontend && run-frontend.bat"

echo.
echo Both servers are starting up! 
echo Frontend will be available at http://localhost:5173
echo Backend will be available at http://localhost:8080
echo.
pause
