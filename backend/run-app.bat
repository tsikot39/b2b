@echo off
cd /d "C:\Users\User\Desktop\Projects\b2b\backend"
set DATABASE_URL=jdbc:postgresql://db.sagjkxxveuuksopjdvid.supabase.co:5432/postgres
set DATABASE_USERNAME=postgres
set DATABASE_PASSWORD=n4w5rb

echo Starting B2B Marketplace Backend...
echo Database URL: %DATABASE_URL%
echo Database Username: %DATABASE_USERNAME%

gradlew.bat bootRun
