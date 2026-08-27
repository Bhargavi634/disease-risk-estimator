# Getting Started with Disease Risk Estimator

## Quick Start (5 minutes)

### Using Docker (Easiest)

```bash
# 1. Clone the repository
git clone https://github.com/Bhargavi634/disease-risk-estimator.git
cd disease-risk-estimator

# 2. Start services
docker-compose up -d

# 3. Wait for services to be ready (30-60 seconds)
docker-compose logs -f

# 4. Open in browser
# Frontend: http://localhost:3000
# Backend API: http://localhost:8080
```

### Test Login

```
Email: admin@example.com
Password: admin123
```

## Manual Setup (If not using Docker)

### Step 1: Database Setup

```bash
# Create database
mysql -u root -p -e "CREATE DATABASE disease_estimator;"

# Update credentials in src/main/resources/application.properties
```

### Step 2: Backend

```bash
mvn clean install
mvn spring-boot:run
# Backend runs on http://localhost:8080
```

### Step 3: Frontend

```bash
cd frontend
npm install
npm run dev
# Frontend runs on http://localhost:3000
```

## Features to Try

1. **Create a Patient**
   - Click "Add Patient" on dashboard
   - Fill in health metrics
   - Save

2. **Run Risk Assessment**
   - Click "Risk Assessment" on patient card
   - Select disease type
   - Click "Calculate Risk"
   - View results and recommendations

3. **Explore Risk Levels**
   - LOW (Green): Risk score 0-25
   - MEDIUM (Yellow): Risk score 25-50
   - HIGH (Orange): Risk score 50-75
   - CRITICAL (Red): Risk score 75-100

## Troubleshooting

### Port Already in Use

```bash
# Change port in docker-compose.yml or application.properties
# Backend: default 8080
# Frontend: default 3000
# MySQL: default 3306
```

### Database Connection Error

```bash
# Check MySQL is running
docker-compose logs mysql

# Verify credentials in application.properties
```

### Frontend Not Connecting to Backend

```bash
# Check if backend is running
curl http://localhost:8080/api/auth/login

# Check CORS configuration in backend
# Update API URL in frontend/src/api/axios.ts if needed
```

## API Testing

### Using cURL

```bash
# Register user
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123",
    "firstName": "John",
    "lastName": "Doe"
  }'

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email": "test@example.com", "password": "password123"}'
```

### Using Postman

1. Import API collection (if available)
2. Set base URL: `http://localhost:8080/api`
3. Use token from login response in Authorization header

## Performance Tips

- Use SSD for database storage
- Increase JVM heap memory if needed: `JAVA_OPTS=-Xmx2048m`
- Enable database query caching
- Use frontend build (production mode) for deployment

## Production Checklist

- [ ] Change JWT secret key
- [ ] Enable HTTPS/SSL
- [ ] Set strong database passwords
- [ ] Configure firewall rules
- [ ] Enable database backups
- [ ] Set up monitoring & logging
- [ ] Configure email notifications
- [ ] Test with realistic data volume

## Next Steps

- Read full [README.md](./README.md)
- Check [API Documentation](./API.md)
- Review [Database Schema](./SCHEMA.md)
- Explore [Contributing Guidelines](./CONTRIBUTING.md)

## Support

Stuck? Open an issue on GitHub or check the troubleshooting section above.
