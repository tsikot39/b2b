@echo off
echo 🐘 Testing PostgreSQL Cloud Connection...
echo ==========================================

REM Check if environment variables are set
if "%DATABASE_URL%"=="" (
    echo ❌ DATABASE_URL not set!
    echo.
    echo Please set your environment variables first:
    echo.
    echo $env:DATABASE_URL="your-database-url"
    echo $env:DATABASE_USERNAME="your-username" 
    echo $env:DATABASE_PASSWORD="your-password"
    echo.
    pause
    exit /b 1
)

echo ✅ Environment variables found
echo Database URL: %DATABASE_URL%
echo Username: %DATABASE_USERNAME%
echo.

echo 🔍 Testing Spring Boot connection...
cd backend

REM Run a simple connection test
echo Starting application to test database connection...
gradlew.bat bootRun --args="--spring.jpa.hibernate.ddl-auto=validate --logging.level.com.zaxxer.hikari=DEBUG --server.port=8081"

echo.
echo ✅ If you see "Started B2bMarketplaceApplication" above, your database connection is working!
echo 🎉 You can now run: npm run dev
echo.
pause
