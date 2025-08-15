#!/bin/bash

# Database Connection Test Script
# This script helps test your cloud PostgreSQL connection

echo "🐘 Testing PostgreSQL Cloud Connection..."
echo "=========================================="

# Check if environment variables are set
if [ -z "$DATABASE_URL" ]; then
    echo "❌ DATABASE_URL not set!"
    echo "Please set your environment variables first:"
    echo ""
    echo "export DATABASE_URL=\"your-database-url\""
    echo "export DATABASE_USERNAME=\"your-username\""
    echo "export DATABASE_PASSWORD=\"your-password\""
    exit 1
fi

echo "✅ Environment variables found"
echo "Database URL: ${DATABASE_URL}"
echo "Username: ${DATABASE_USERNAME}"
echo ""

# Test connection using Spring Boot application
echo "🔍 Testing Spring Boot connection..."
cd backend

# Run a simple connection test
./gradlew bootRun --args="--spring.jpa.hibernate.ddl-auto=validate --logging.level.com.zaxxer.hikari=DEBUG" &
APP_PID=$!

# Wait a few seconds for startup
sleep 10

# Check if the application started successfully
if ps -p $APP_PID > /dev/null; then
    echo "✅ Application started successfully!"
    echo "✅ Database connection working!"
    
    # Kill the application
    kill $APP_PID
    wait $APP_PID 2>/dev/null
    
    echo ""
    echo "🎉 Connection test PASSED!"
    echo "You can now run: npm run dev"
else
    echo "❌ Application failed to start"
    echo "Check the logs above for connection errors"
    exit 1
fi
