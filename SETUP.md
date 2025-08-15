# B2B Marketplace - Project Setup Instructions

## 📋 Overview

This is a comprehensive Multi-Vendor B2B E-commerce Marketplace built with modern technologies and following industry best practices. The project includes a React TypeScript frontend, Java Spring Boot backend, and complete DevOps infrastructure.

## 🏗️ Architecture

### Tech Stack

- **Frontend**: React 18+ with TypeScript, Vite, Tailwind CSS, shadcn/ui
- **Backend**: Java 17 with Spring Boot 3+, Spring Security, Spring Data JPA
- **Databases**: PostgreSQL (primary), Redis (cache), MongoDB (catalog)
- **Search**: Elasticsearch with Kibana
- **Message Queue**: RabbitMQ
- **File Storage**: AWS S3 compatible (MinIO for development)
- **Containerization**: Docker with Kubernetes support

### Project Structure

```
b2b-marketplace/
├── frontend/              # React TypeScript application
├── backend/              # Spring Boot application
├── docker/               # Docker configurations
├── k8s/                  # Kubernetes manifests
├── docs/                 # Documentation
└── setup-dev.sh         # Development setup script
```

## 🚀 Quick Start

### Prerequisites

- **Node.js 18+** - Frontend development
- **Java 17+** - Backend development
- **Docker & Docker Compose** - Infrastructure services
- **Git** - Version control

### Development Setup

1. **Clone and Navigate**

   ```bash
   git clone <your-repo-url>
   cd b2b-marketplace
   ```

2. **Run Setup Script**

   ```bash
   chmod +x setup-dev.sh
   ./setup-dev.sh
   ```

3. **Start Backend**

   ```bash
   cd backend
   ./gradlew bootRun
   ```

4. **Start Frontend**
   ```bash
   cd frontend
   npm install
   npm run dev
   ```

## 🔧 Manual Setup

### Infrastructure Services

Start all infrastructure services using Docker Compose:

```bash
cd docker
docker-compose -f docker-compose.dev.yml up -d
```

This starts:

- PostgreSQL (port 5432)
- Redis (port 6379)
- MongoDB (port 27017)
- RabbitMQ (port 5672, management UI: 15672)
- Elasticsearch (port 9200)
- Kibana (port 5601)
- MinIO (port 9000, console: 9001)
- MailHog (SMTP: 1025, UI: 8025)

### Backend Setup

```bash
cd backend

# Build application
./gradlew build

# Run with development profile
./gradlew bootRun --args='--spring.profiles.active=dev'
```

### Frontend Setup

```bash
cd frontend

# Install dependencies
npm install

# Start development server
npm run dev
```

## 📊 Service URLs

| Service             | URL                                          | Description              |
| ------------------- | -------------------------------------------- | ------------------------ |
| Frontend            | http://localhost:5173                        | React application        |
| Backend API         | http://localhost:8080                        | Spring Boot REST API     |
| Swagger UI          | http://localhost:8080/api/v1/swagger-ui.html | API documentation        |
| pgAdmin             | http://localhost:8080                        | PostgreSQL management    |
| Redis Commander     | http://localhost:8081                        | Redis management         |
| RabbitMQ Management | http://localhost:15672                       | Message queue management |
| Kibana              | http://localhost:5601                        | Elasticsearch management |
| MinIO Console       | http://localhost:9001                        | S3-compatible storage    |
| MailHog             | http://localhost:8025                        | Email testing            |

## 🔐 Default Credentials

**Database:**

- PostgreSQL: `b2b_user` / `your_secure_password_here`

**Management UIs:**

- RabbitMQ: `admin` / `your_rabbitmq_password_here`
- MinIO: `minioadmin` / `your_minio_password_here`
- pgAdmin: `admin@b2bmarketplace.com` / `your_pgadmin_password_here`

> ⚠️ **Security Note**: Change all default passwords before deploying to production!

## 🏢 Business Features

### User Management

- Multi-role authentication (Buyers, Vendors, Admins)
- Company profile management
- Role-based permissions
- Email verification and password reset

### Vendor Management

- Vendor registration and verification workflow
- Vendor dashboard with analytics
- Commission tracking and payments
- Product catalog management

### Product Management

- Advanced product catalog with categories and brands
- Product variations and pricing tiers
- Bulk product upload (CSV/Excel)
- Inventory management with stock tracking
- Product approval workflow

### Order Management

- Shopping cart with bulk ordering
- Quote requests and negotiations
- Multi-vendor order splitting
- Order tracking and status updates
- Invoice generation

### Search & Discovery

- Elasticsearch-powered search
- Advanced filtering and faceting
- Product recommendations
- Category-based navigation

## 🛠️ Development Commands

### Backend

```bash
# Build
./gradlew build

# Run tests
./gradlew test

# Generate test coverage
./gradlew jacocoTestReport

# Run with specific profile
./gradlew bootRun --args='--spring.profiles.active=dev'

# Database migration
./gradlew flywayMigrate
```

### Frontend

```bash
# Development server
npm run dev

# Build for production
npm run build

# Run tests
npm run test

# Lint code
npm run lint

# Type checking
npm run type-check
```

## 🐳 Docker Deployment

### Build Images

```bash
# Backend
cd backend
docker build -t b2b-marketplace-backend .

# Frontend
cd frontend
docker build -t b2b-marketplace-frontend .
```

### Production Deployment

```bash
# Using Docker Compose
docker-compose -f docker/docker-compose.prod.yml up -d

# Using Kubernetes
kubectl apply -f k8s/
```

## 🧪 Testing

### Backend Testing

- **Unit Tests**: JUnit 5 with Mockito
- **Integration Tests**: TestContainers for database testing
- **API Tests**: MockMvc for REST API testing

### Frontend Testing

- **Unit Tests**: Vitest with React Testing Library
- **Component Tests**: Isolated component testing
- **E2E Tests**: Cypress (configuration ready)

## 📈 Monitoring & Observability

### Application Monitoring

- Spring Boot Actuator endpoints
- Prometheus metrics export
- Health checks and readiness probes

### Infrastructure Monitoring

- Docker container health checks
- Kubernetes liveness and readiness probes
- Log aggregation and structured logging

## 🔒 Security Features

### Authentication & Authorization

- JWT-based authentication with refresh tokens
- Role-based access control (RBAC)
- Permission-based authorization

### Security Measures

- Input validation with Bean Validation and Zod
- XSS protection and CSRF prevention
- SQL injection prevention
- Rate limiting and DDoS protection
- Secure file upload validation

## 🚀 Performance Optimizations

### Backend

- Database query optimization with JPA indexes
- Redis caching for frequent queries
- Connection pooling
- Async processing with RabbitMQ

### Frontend

- Code splitting and lazy loading
- Image optimization
- Bundle optimization with Vite
- Service worker ready (PWA support)

## 📚 API Documentation

The REST API is fully documented with OpenAPI 3.0 specification:

- **Swagger UI**: http://localhost:8080/api/v1/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api/v1/api-docs

## 🌍 Internationalization

The application supports multiple languages:

- React i18next for frontend internationalization
- Spring Boot MessageSource for backend messages
- RTL language support ready

## 📱 Progressive Web App (PWA)

The frontend is PWA-ready with:

- Service worker configuration
- Offline support capabilities
- App manifest for mobile installation
- Responsive design for all device sizes

## 🔄 CI/CD Pipeline

The project includes GitHub Actions workflows for:

- Automated testing on pull requests
- Code quality checks and security scanning
- Docker image building and publishing
- Automated deployment to staging/production

## 📞 Support & Contributing

### Development Team Contact

- **Lead Developer**: [Your Name]
- **Architecture**: Spring Boot 3, React 18, PostgreSQL
- **Deployment**: Docker, Kubernetes, AWS

### Contributing Guidelines

1. Fork the repository
2. Create a feature branch
3. Commit your changes with clear messages
4. Add tests for new functionality
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

---

**Happy Coding!** 🎉

For additional support, please check the documentation in the `/docs` folder or create an issue in the project repository.
