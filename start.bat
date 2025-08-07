@echo off
echo 🚀 Starting Todo Application...

REM Check if ports are in use
netstat -an | findstr ":8080" >nul
if %errorlevel% equ 0 (
    echo ❌ Port 8080 is already in use. Please stop the application using that port first.
    pause
    exit /b 1
)

netstat -an | findstr ":3000" >nul
if %errorlevel% equ 0 (
    echo ❌ Port 3000 is already in use. Please stop the application using that port first.
    pause
    exit /b 1
)

echo 📦 Installing frontend dependencies...
cd frontend
call npm install
if %errorlevel% neq 0 (
    echo ❌ Failed to install frontend dependencies
    pause
    exit /b 1
)

echo 🔧 Starting backend (Spring Boot)...
cd ..\backend
start "Spring Boot Backend" cmd /k "mvnw.cmd spring-boot:run"

echo ⏳ Waiting for backend to start...
timeout /t 10 /nobreak >nul

echo 🎨 Starting frontend (Next.js)...
cd ..\frontend
start "Next.js Frontend" cmd /k "npm run dev"

echo ✅ Applications started!
echo 📱 Frontend: http://localhost:3000
echo 🔌 Backend: http://localhost:8080
echo 🗄️  H2 Console: http://localhost:8080/h2-console
echo.
echo Press any key to stop both applications...
pause >nul

echo 🛑 Stopping applications...
taskkill /f /im java.exe >nul 2>&1
taskkill /f /im node.exe >nul 2>&1
echo ✅ Applications stopped
pause 