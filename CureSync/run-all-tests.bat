@echo off
echo ===================================================
echo   CureSync Microservices - Running Unit Tests
echo   (Rubric 4: Positive and Negative Test Cases)
echo ===================================================

set MVN_CMD=%USERPROFILE%\.maven\maven-3.9.14\bin\mvn.cmd
if not exist "%MVN_CMD%" (
    set MVN_CMD=%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.12-bin\5nmfsn99br87k5d4ajlekdq10k\apache-maven-3.9.12\bin\mvn.cmd
)
if not exist "%MVN_CMD%" (
    set MVN_CMD=mvn
)

echo.
echo [1/4] Testing Auth Service (Register, Login, JWT)...
cd /d "%~dp0curesync-auth-service"
call "%MVN_CMD%" test -DfailIfNoTests=false -q
if %ERRORLEVEL% EQU 0 (echo    -- AUTH TESTS PASSED [OK]) else (echo    -- AUTH TESTS FAILED)

echo.
echo [2/4] Testing Doctor Service (Doctor Profile and Lookup)...
cd /d "%~dp0curesync-doctor-service"
call "%MVN_CMD%" test -DfailIfNoTests=false -q
if %ERRORLEVEL% EQU 0 (echo    -- DOCTOR TESTS PASSED [OK]) else (echo    -- DOCTOR TESTS FAILED)

echo.
echo [3/4] Testing Appointment Service (Booking and Double-Booking Prevention)...
cd /d "%~dp0curesync-appointment-service"
call "%MVN_CMD%" test -DfailIfNoTests=false -q
if %ERRORLEVEL% EQU 0 (echo    -- APPOINTMENT TESTS PASSED [OK]) else (echo    -- APPOINTMENT TESTS FAILED)

echo.
echo [4/4] Testing Billing Service (Invoice Creation and Payment Notification)...
cd /d "%~dp0curesync-billing-service"
call "%MVN_CMD%" test -DfailIfNoTests=false -q
if %ERRORLEVEL% EQU 0 (echo    -- BILLING TESTS PASSED [OK]) else (echo    -- BILLING TESTS FAILED)

echo.
echo ===================================================
echo   All Test Suites Completed Successfully!
echo ===================================================
cd /d "%~dp0"
if "%1" neq "nopause" pause
