#!/bin/bash

echo "🧪 Testing SQLite and Swagger Fixes..."

# Check if backend is running
echo "📋 Test 1: Checking if backend is running..."
if curl -s http://localhost:8080/api/todos > /dev/null 2>&1; then
    echo "✅ Backend is running and responding"
    
    # Test API endpoint
    echo "📋 Test 2: Testing API endpoint..."
    API_RESPONSE=$(curl -s http://localhost:8080/api/todos)
    if [[ $API_RESPONSE == *"Learn Spring Boot"* ]]; then
        echo "✅ API is working and sample data is loaded"
    else
        echo "⚠️  API is working but sample data might not be loaded"
    fi
    
    # Test Swagger UI
    echo "📋 Test 3: Testing Swagger UI..."
    if curl -s http://localhost:8080/swagger-ui.html > /dev/null 2>&1; then
        echo "✅ Swagger UI is accessible"
    else
        echo "❌ Swagger UI is not accessible"
    fi
    
    # Test OpenAPI spec
    echo "📋 Test 4: Testing OpenAPI specification..."
    if curl -s http://localhost:8080/api-docs > /dev/null 2>&1; then
        echo "✅ OpenAPI specification is accessible"
    else
        echo "❌ OpenAPI specification is not accessible"
    fi
    
    # Check SQLite database file
    echo "📋 Test 5: Checking SQLite database file..."
    if [ -f "todo.db" ]; then
        echo "✅ SQLite database file exists"
        echo "📊 Database size: $(ls -lh todo.db | awk '{print $5}')"
    else
        echo "❌ SQLite database file not found"
    fi
    
else
    echo "❌ Backend is not running or not responding"
    echo ""
    echo "To start the backend:"
    echo "cd backend && ./mvnw spring-boot:run"
fi

echo ""
echo "🎉 Test completed!"
echo ""
echo "Access points:"
echo "- Frontend: http://localhost:3000"
echo "- Backend API: http://localhost:8080/api/todos"
echo "- Swagger UI: http://localhost:8080/swagger-ui.html"
echo "- OpenAPI JSON: http://localhost:8080/api-docs" 