@echo off
title CureSync Microservices Terminator
echo ==========================================================
echo        Stopping All CureSync Microservice Processes
echo ==========================================================

for /f "tokens=5" %%a in ('netstat -ano ^| findstr ":8761 :8080 :8081 :8083 :8084 :8085" ^| findstr "LISTENING"') do (
    echo Stopping PID %%a...
    taskkill /F /PID %%a 2>nul
)

echo.
echo ==========================================================
echo   All CureSync microservice ports have been released!
echo ==========================================================
pause
