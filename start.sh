#!/bin/bash

echo "🚀 Starting Todo Application..."

# Function to check if a port is in use
check_port() {
    if lsof -Pi :$1 -sTCP:LISTEN -t >/dev/null ; then
        echo "❌ Port $1 is already in use. Please stop the application using that port first."
        exit 1
    fi
}

# Check if ports are available
check_port 8080
check_port 3000

echo "📦 Installing frontend dependencies..."
cd frontend
npm install

echo "🔧 Starting backend (Spring Boot)..."
cd ../backend
./mvnw spring-boot:run &
BACKEND_PID=$!

echo "⏳ Waiting for backend to start..."
sleep 10

echo "🎨 Starting frontend (Next.js)..."
cd ../frontend
npm run dev &
FRONTEND_PID=$!

echo "✅ Applications started!"
echo "📱 Frontend: http://localhost:3000"
echo "🔌 Backend: http://localhost:8080"
echo "🗄️  H2 Console: http://localhost:8080/h2-console"
echo ""
echo "Press Ctrl+C to stop both applications"

# Function to cleanup on exit
cleanup() {
    echo ""
    echo "🛑 Stopping applications..."
    kill $BACKEND_PID 2>/dev/null
    kill $FRONTEND_PID 2>/dev/null
    echo "✅ Applications stopped"
    exit 0
}

# Set up signal handlers
trap cleanup SIGINT SIGTERM

# Wait for both processes
wait 