# 🐘 PostgreSQL Cloud Database Setup Guide

This guide will help you connect your B2B Marketplace to a cloud PostgreSQL database.

## 🌟 Option 1: Supabase (Recommended)

### Step 1: Create Supabase Project

1. Visit [supabase.com](https://supabase.com)
2. Sign up with GitHub or email
3. Click **"New Project"**
4. Fill in details:
   - **Project Name**: `b2b-marketplace`
   - **Database Password**: Generate a strong password ⚠️ **SAVE THIS!**
   - **Region**: Select closest to your location
5. Click **"Create new project"** (takes ~2 minutes)

### Step 2: Get Database Connection Details

1. In your Supabase dashboard, go to **Settings** → **Database**
2. Copy the **Connection string** (it looks like this):
   ```
   postgresql://postgres:[YOUR-PASSWORD]@db.xxxxxxxxxxxxx.supabase.co:5432/postgres
   ```

### Step 3: Configure Your Application

1. Copy the example environment file:

   ```bash
   cp .env.example .env
   ```

2. Edit the `.env` file with your Supabase details:
   ```env
   DATABASE_URL=jdbc:postgresql://db.xxxxxxxxxxxxx.supabase.co:5432/postgres
   DATABASE_USERNAME=postgres
   DATABASE_PASSWORD=your_supabase_password_here
   ```

## 🚀 Option 2: Neon (Great Alternative)

### Step 1: Create Neon Account

1. Visit [neon.tech](https://neon.tech)
2. Sign up with GitHub
3. Create a new project: `b2b-marketplace`

### Step 2: Get Connection String

1. In your Neon dashboard, go to **Connection Details**
2. Copy the connection string:
   ```
   postgresql://username:password@ep-xxx-xxx.us-east-2.aws.neon.tech/neondb
   ```

### Step 3: Configure Environment

```env
DATABASE_URL=jdbc:postgresql://ep-xxx-xxx.us-east-2.aws.neon.tech/neondb
DATABASE_USERNAME=your_neon_username
DATABASE_PASSWORD=your_neon_password
```

## 🛠️ Option 3: Railway

### Step 1: Create Railway Account

1. Visit [railway.app](https://railway.app)
2. Sign up with GitHub
3. Create a new project
4. Add PostgreSQL service

### Step 2: Get Database URL

1. Click on PostgreSQL service
2. Go to **Connect** tab
3. Copy the connection string

### Step 3: Configure Environment

```env
DATABASE_URL=jdbc:postgresql://containers-us-west-xxx.railway.app:7432/railway
DATABASE_USERNAME=postgres
DATABASE_PASSWORD=your_railway_password
```

## ⚙️ Testing Your Connection

### Step 1: Set Environment Variables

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

### Step 2: Run the Application

```bash
cd backend
./gradlew bootRun
```

### Step 3: Verify Connection

Look for this in the logs:

```
✅ HikariPool-1 - Starting...
✅ HikariPool-1 - Start completed.
✅ Started B2bMarketplaceApplication in X.XXX seconds
```

## 🔧 Troubleshooting

### Error: "Connection refused"

- ✅ Check your database URL format
- ✅ Ensure your database is running
- ✅ Verify firewall settings

### Error: "Authentication failed"

- ✅ Double-check username and password
- ✅ Ensure special characters are URL-encoded

### Error: "SSL connection required"

Add to your database URL:

```
?sslmode=require
```

### Error: "Too many connections"

Reduce connection pool size in application.yml:

```yaml
spring:
  datasource:
    hikari:
      maximum-pool-size: 5
```

## 🔐 Security Best Practices

1. **Never commit `.env` files** to version control
2. **Use strong passwords** (20+ characters)
3. **Enable SSL** connections
4. **Restrict database access** by IP if possible
5. **Rotate passwords** regularly

## 📝 Next Steps

After successful connection:

1. **Run database migrations**: `./gradlew flywayMigrate`
2. **Seed initial data**: Create seed scripts
3. **Test CRUD operations**: Use the REST endpoints
4. **Monitor performance**: Check connection pool metrics

## 💡 Pro Tips

- **Supabase** includes built-in authentication and real-time features
- **Neon** offers database branching for testing
- **Railway** provides simple deployment pipelines
- All three have generous free tiers perfect for development

## 🆘 Need Help?

If you encounter issues:

1. Check the application logs for detailed error messages
2. Verify your cloud database is accessible via pgAdmin or similar tool
3. Test the connection string in a simple database client first

Happy coding! 🚀
