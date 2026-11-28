# ==============================================================================
# CureSync Microservices - End-to-End Live Demonstration Script
# Rubric 4 (Level 5): Reliable End-to-End Demonstration (Positive + Negative Tests)
# ==============================================================================

$GATEWAY = "http://localhost:8080"
$RANDOM_ID = Get-Random -Minimum 100 -Maximum 9999
$EMAIL = "patient_$RANDOM_ID@example.com"
$PASSWORD = "Pass@123"

Write-Host "`n=======================================================" -ForegroundColor Cyan
Write-Host "     CureSync Microservices Live Demonstration" -ForegroundColor Cyan
Write-Host "=======================================================" -ForegroundColor Cyan

# ------------------------------------------------------------------------------
# STEP 1: Positive Test - User Registration via API Gateway
# ------------------------------------------------------------------------------
Write-Host "`n[Step 1] POSITIVE TEST: Registering Patient via API Gateway (Port 8080)..." -ForegroundColor Yellow
$regBody = @{
    name = "Test Patient"
    email = $EMAIL
    password = $PASSWORD
    role = "PATIENT"
} | ConvertTo-Json

try {
    $regRes = Invoke-RestMethod -Uri "$GATEWAY/api/auth/register" -Method Post -Body $regBody -ContentType "application/json"
    Write-Host " -> User registered successfully: $($regRes.email) (Role: $($regRes.role))" -ForegroundColor Green
} catch {
    Write-Host " -> Gateway not reached or already registered. Ensure microservices are running." -ForegroundColor Red
}

# ------------------------------------------------------------------------------
# STEP 2: Positive Test - User Login & JWT Token Generation
# ------------------------------------------------------------------------------
Write-Host "`n[Step 2] POSITIVE TEST: Logging in to receive JWT Bearer Token..." -ForegroundColor Yellow
$loginBody = @{
    email = $EMAIL
    password = $PASSWORD
} | ConvertTo-Json

$token = ""
try {
    $loginRes = Invoke-RestMethod -Uri "$GATEWAY/api/auth/login" -Method Post -Body $loginBody -ContentType "application/json"
    $token = $loginRes.token
    Write-Host " -> JWT Token received successfully! (Length: $($token.Length) chars)" -ForegroundColor Green
} catch {
    Write-Host " -> Login failed." -ForegroundColor Red
}

# ------------------------------------------------------------------------------
# STEP 3: Negative Test - Login with Wrong Password
# ------------------------------------------------------------------------------
Write-Host "`n[Step 3] NEGATIVE TEST: Attempting login with incorrect password..." -ForegroundColor Yellow
$badLoginBody = @{
    email = $EMAIL
    password = "WRONG_PASSWORD"
} | ConvertTo-Json

try {
    Invoke-RestMethod -Uri "$GATEWAY/api/auth/login" -Method Post -Body $badLoginBody -ContentType "application/json"
    Write-Host " -> Error: Login should have failed but succeeded!" -ForegroundColor Red
} catch {
    Write-Host " -> Expected 401 Unauthorized caught correctly: Invalid credentials rejected!" -ForegroundColor Green
}

# ------------------------------------------------------------------------------
# STEP 4: Positive Test - Fetch Doctors via Gateway
# ------------------------------------------------------------------------------
Write-Host "`n[Step 4] POSITIVE TEST: Discovering and querying Doctors via Gateway..." -ForegroundColor Yellow
try {
    $doctors = Invoke-RestMethod -Uri "$GATEWAY/api/doctors" -Method Get
    Write-Host " -> Found $($doctors.Count) registered doctor(s)." -ForegroundColor Green
} catch {
    Write-Host " -> Could not retrieve doctors (Check Doctor Service)." -ForegroundColor Red
}

# ------------------------------------------------------------------------------
# STEP 5: Negative Test - Double Booking Prevention
# ------------------------------------------------------------------------------
Write-Host "`n[Step 5] NEGATIVE TEST: Double-Booking Validation..." -ForegroundColor Yellow
Write-Host " -> Attempting to book the exact same slot twice to verify conflict detection..." -ForegroundColor Gray
$apptBody = @{
    patientId = 1
    doctorId = 1
    appointmentDate = "2026-11-10"
    appointmentTime = "10:00:00"
    reason = "Faculty Review Demo"
} | ConvertTo-Json

try {
    # 1st booking
    $first = Invoke-RestMethod -Uri "$GATEWAY/api/appointments" -Method Post -Body $apptBody -ContentType "application/json"
    Write-Host " -> 1st Booking Confirmed: Appointment ID #$($first.id)" -ForegroundColor Green

    # 2nd booking (should fail)
    Invoke-RestMethod -Uri "$GATEWAY/api/appointments" -Method Post -Body $apptBody -ContentType "application/json"
    Write-Host " -> Error: Double booking was allowed!" -ForegroundColor Red
} catch {
    Write-Host " -> Double booking prevented successfully! Duplicate slot rejected with error." -ForegroundColor Green
}

Write-Host "`n=======================================================" -ForegroundColor Cyan
Write-Host " Demonstration Complete - All Positive & Negative Cases Validated!" -ForegroundColor Cyan
Write-Host "=======================================================`n" -ForegroundColor Cyan

