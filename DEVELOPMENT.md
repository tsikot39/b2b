# Development Guide

## Quick Start Commands

All commands should be run from the **root directory** (`C:\Users\User\Desktop\Projects\b2b\`):

## 🗄️ **FIRST: Set up Cloud Database**

**Important**: Before running the application, you need to set up a PostgreSQL database.

### Option 1: Use Cloud Database (Recommended)

1. Follow the setup guide: [DATABASE_SETUP.md](./DATABASE_SETUP.md)
2. Choose a provider: **Supabase**, **Neon**, or **Railway** (all have free tiers)
3. Set your environment variables:

**Windows (PowerShell):**

```powershell
$env:DATABASE_URL="jdbc:postgresql://your-cloud-db-url"
$env:DATABASE_USERNAME="your-username"
$env:DATABASE_PASSWORD="your-password"
```

**macOS/Linux:**

```bash
export DATABASE_URL="jdbc:postgresql://your-cloud-db-url"
export DATABASE_USERNAME="your-username"
export DATABASE_PASSWORD="your-password"
```

### Option 2: Test Your Connection

Run the test script to verify your database connection:

```bash
# Windows
test-db-connection.bat

# macOS/Linux
./test-db-connection.sh
```

## 🚀 Start Both Frontend + Backend

```bash
npm run dev
```

This will start:

- **Frontend**: http://localhost:5173/
- **Backend**: http://localhost:8080/ (requires PostgreSQL)

### 🎨 Start Frontend Only

```bash
npm run dev:frontend-only
```

This will only start the frontend at http://localhost:5173/

### 🏗️ Build Both Projects

```bash
npm run build
```

### 🧪 Test Both Projects

```bash
npm run test
```

### 📦 Install Dependencies

```bash
npm run install:all
```

### 🐳 Start Infrastructure (Docker)

```bash
npm run docker:up
```

### 🧹 Clean Projects

```bash
npm run clean
```

## Individual Commands

### Frontend Only

- `npm run dev:frontend` - Start frontend dev server
- `npm run build:frontend` - Build frontend for production
- `npm run test:frontend` - Run frontend tests

### Backend Only

- `npm run dev:backend` - Start backend server
- `npm run build:backend` - Build backend
- `npm run test:backend` - Run backend tests

## Prerequisites

### For Frontend

- Node.js 18+
- npm 9+

### For Backend

- Java 21
- PostgreSQL (for full functionality)

## Current Status

✅ **Frontend**: Fully functional with modern UI, routing, and Tailwind CSS
✅ **Backend**: Compiles successfully, needs database connection
❌ **Database**: PostgreSQL not running (backend will fail without it)

## Notes

- The frontend works independently and has a complete UI
- The backend requires PostgreSQL to be running on localhost:5432
- Use `npm run dev:frontend-only` if you just want to see the UI
- Use `npm run docker:up` to start infrastructure services (if Docker Compose is configured)
