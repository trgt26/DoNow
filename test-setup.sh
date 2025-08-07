#!/bin/bash

echo "🧪 Testing Todo Application Setup..."

# Test 1: Check if Maven wrapper exists and is executable
echo "📋 Test 1: Checking Maven wrapper..."
if [ -f "backend/mvnw" ]; then
    echo "✅ Maven wrapper exists"
    if [ -x "backend/mvnw" ]; then
        echo "✅ Maven wrapper is executable"
    else
        echo "⚠️  Maven wrapper is not executable, making it executable..."
        chmod +x backend/mvnw
    fi
else
    echo "❌ Maven wrapper not found"
    exit 1
fi

# Test 2: Check if frontend dependencies are installed
echo "📋 Test 2: Checking frontend dependencies..."
if [ -d "frontend/node_modules" ]; then
    echo "✅ Frontend dependencies are installed"
else
    echo "⚠️  Frontend dependencies not found, installing..."
    cd frontend
    npm install
    cd ..
fi

# Test 3: Check TypeScript configuration
echo "📋 Test 3: Checking TypeScript configuration..."
if [ -f "frontend/tsconfig.json" ]; then
    echo "✅ TypeScript configuration exists"
    # Check if the file is valid JSON
    if node -e "JSON.parse(require('fs').readFileSync('frontend/tsconfig.json', 'utf8'))" 2>/dev/null; then
        echo "✅ TypeScript configuration is valid JSON"
    else
        echo "❌ TypeScript configuration is invalid JSON"
        exit 1
    fi
else
    echo "❌ TypeScript configuration not found"
    exit 1
fi

# Test 4: Check Next.js configuration
echo "📋 Test 4: Checking Next.js configuration..."
if [ -f "frontend/next.config.js" ]; then
    echo "✅ Next.js configuration exists"
else
    echo "❌ Next.js configuration not found"
    exit 1
fi

echo ""
echo "🎉 All tests passed! The application should be ready to run."
echo ""
echo "To start the application:"
echo "1. Backend: cd backend && ./mvnw spring-boot:run"
echo "2. Frontend: cd frontend && npm run dev"
echo ""
echo "Or use the start script: ./start.sh" 