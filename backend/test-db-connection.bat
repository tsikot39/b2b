@echo off
echo Testing PostgreSQL Database Connection...
echo.

REM Load environment variables from .env file
for /f "delims=" %%i in (.env) do set "%%i"

echo Database Host: %DATABASE_HOST%
echo Database Name: %DATABASE_NAME%
echo Database User: %DATABASE_USERNAME%
echo.

REM Test using psql if available
where psql >nul 2>nul
if %errorlevel% equ 0 (
    echo Testing connection with psql...
    psql "%DATABASE_URL%" -c "SELECT version();"
    if %errorlevel% equ 0 (
        echo ✓ Database connection successful!
    ) else (
        echo ✗ Database connection failed!
    )
) else (
    echo psql not found. Please install PostgreSQL client tools to test connection.
    echo.
    echo Connection details:
    echo URL: %DATABASE_URL%
    echo.
    echo You can test manually by:
    echo 1. Installing PostgreSQL client tools
    echo 2. Running: psql "%DATABASE_URL%" -c "SELECT version();"
)

echo.
pause
