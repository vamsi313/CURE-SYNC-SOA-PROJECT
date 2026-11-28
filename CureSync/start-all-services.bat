@echo off
title CureSync Microservices Launcher
echo ==========================================================
echo        CureSync Microservices - Starting All Services
echo ==========================================================

set ROOT_DIR=%~dp0

echo.
echo [1/6] Starting Eureka Discovery Server (Port 8761)...
start "CureSync - Eureka Server (8761)" java -jar "%ROOT_DIR%curesync-eureka-server\target\curesync-eureka-server-1.0.0.jar"
echo       Waiting 8 seconds for Eureka Server to initialize...
timeout /t 8 /nobreak > nul

echo [2/6] Starting Auth Service (Port 8081)...
start "CureSync - Auth Service (8081)" java -jar "%ROOT_DIR%curesync-auth-service\target\curesync-auth-service-1.0.0.jar"

echo [3/6] Starting Doctor Service (Port 8083)...
start "CureSync - Doctor Service (8083)" java -jar "%ROOT_DIR%curesync-doctor-service\target\curesync-doctor-service-1.0.0.jar"

echo [4/6] Starting Appointment Service (Port 8084)...
start "CureSync - Appointment Service (8084)" java -jar "%ROOT_DIR%curesync-appointment-service\target\curesync-appointment-service-1.0.0.jar"

echo [5/6] Starting Billing Service (Port 8085)...
start "CureSync - Billing Service (8085)" java -jar "%ROOT_DIR%curesync-billing-service\target\curesync-billing-service-1.0.0.jar"

echo [6/6] Starting API Gateway (Port 8080)...
start "CureSync - API Gateway (8080)" java -jar "%ROOT_DIR%curesync-api-gateway\target\curesync-api-gateway-1.0.0.jar"

echo.
echo ==========================================================
echo   All 6 Microservices are launching in separate windows!
echo   Please wait 15-20 seconds for services to register.
echo ==========================================================
echo.
echo Opening Eureka Dashboard in your browser...
start http://localhost:8761
echo.
pause
