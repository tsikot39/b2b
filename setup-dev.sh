#!/bin/bash

# B2B Marketplace Development Setup Script
# This script sets up the development environment for the B2B Marketplace project

echo "🚀 Setting up B2B Marketplace Development Environment"
echo "=================================================="

# Check if Docker is installed
if ! command -v docker &> /dev/null; then
    echo "❌ Docker is not installed. Please install Docker first."
    exit 1
fi

# Check if Docker Compose is installed
if ! command -v docker-compose &> /dev/null; then
    echo "❌ Docker Compose is not installed. Please install Docker Compose first."
    exit 1
fi

# Check if Node.js is installed
if ! command -v node &> /dev/null; then
    echo "❌ Node.js is not installed. Please install Node.js 18+ first."
    exit 1
fi

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "❌ Java is not installed. Please install Java 17+ first."
    exit 1
fi

echo "✅ Prerequisites check passed"
echo ""

# Create necessary directories
echo "📁 Creating necessary directories..."
mkdir -p logs
mkdir -p uploads
mkdir -p docker/init-scripts
mkdir -p docker/mongo-init

# Start infrastructure services
echo "🐳 Starting infrastructure services..."
cd docker
docker-compose -f docker-compose.dev.yml up -d

echo "⏳ Waiting for services to be ready..."
sleep 30

# Check service health
echo "🔍 Checking service health..."
docker-compose -f docker-compose.dev.yml ps

cd ..

# Setup backend
echo "☕ Setting up backend..."
cd backend

# Make gradlew executable
chmod +x ./gradlew

echo "📦 Building backend application..."
./gradlew build -x test

echo "🗄️ Running database migrations..."
./gradlew flywayMigrate

cd ..

# Setup frontend
echo "⚛️ Setting up frontend..."
cd frontend

echo "📦 Installing frontend dependencies..."
npm install

echo "🔧 Building frontend application..."
npm run build

cd ..

# Create environment files
echo "📝 Creating environment files..."

# Backend environment
cat > backend/.env << EOF
# Database Configuration
DATABASE_URL=jdbc:postgresql://localhost:5432/b2b_marketplace_dev
DB_USERNAME=b2b_user
DB_PASSWORD=your_secure_password_here

# Redis Configuration
REDIS_HOST=localhost
REDIS_PORT=6379
REDIS_PASSWORD=

# MongoDB Configuration
MONGODB_URI=mongodb://localhost:27017/b2b_catalog_dev

# RabbitMQ Configuration
RABBITMQ_HOST=localhost
RABBITMQ_PORT=5672
RABBITMQ_USERNAME=admin
RABBITMQ_PASSWORD=your_rabbitmq_password_here

# Elasticsearch Configuration
ELASTICSEARCH_URI=http://localhost:9200

# JWT Configuration
JWT_SECRET=your_jwt_secret_key_here_make_it_very_long_and_secure

# Email Configuration
MAIL_USERNAME=your_email_username
MAIL_PASSWORD=your_email_password

# AWS S3 Configuration
AWS_REGION=us-east-1
AWS_ACCESS_KEY=your_aws_access_key
AWS_SECRET_KEY=your_aws_secret_key
AWS_S3_BUCKET=b2b-marketplace-files-dev

# Stripe Configuration
STRIPE_PUBLIC_KEY=your_stripe_public_key
STRIPE_SECRET_KEY=your_stripe_secret_key
EOF

# Frontend environment
cat > frontend/.env << EOF
# API Configuration
VITE_API_BASE_URL=http://localhost:8080/api/v1

# Application Configuration
VITE_APP_NAME=B2B Marketplace
VITE_APP_VERSION=1.0.0
VITE_APP_ENVIRONMENT=development

# Feature Flags
VITE_ENABLE_ANALYTICS=false
VITE_ENABLE_CHAT=false
VITE_ENABLE_NOTIFICATIONS=true

# External Services
VITE_STRIPE_PUBLIC_KEY=your_stripe_public_key
VITE_GOOGLE_ANALYTICS_ID=your_google_analytics_id
EOF

echo ""
echo "🎉 Development environment setup complete!"
echo ""
echo "📊 Service URLs:"
echo "   • Frontend: http://localhost:5173"
echo "   • Backend API: http://localhost:8080"
echo "   • Swagger UI: http://localhost:8080/api/v1/swagger-ui.html"
echo "   • PostgreSQL: localhost:5432"
echo "   • pgAdmin: http://localhost:8080"
echo "   • Redis: localhost:6379"
echo "   • Redis Commander: http://localhost:8081"
echo "   • MongoDB: localhost:27017"
echo "   • RabbitMQ Management: http://localhost:15672"
echo "   • Elasticsearch: http://localhost:9200"
echo "   • Kibana: http://localhost:5601"
echo "   • MinIO Console: http://localhost:9001"
echo "   • MailHog: http://localhost:8025"
echo ""
echo "🚀 To start development:"
echo "   • Backend: cd backend && ./gradlew bootRun"
echo "   • Frontend: cd frontend && npm run dev"
echo ""
echo "🛑 To stop services: cd docker && docker-compose -f docker-compose.dev.yml down"
echo ""
echo "📚 Documentation: http://localhost:8080/api/v1/swagger-ui.html"
echo ""
echo "Happy coding! 🎯"
