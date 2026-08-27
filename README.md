# Disease Risk Estimator

A comprehensive **Java Full Stack Application** for estimating disease risk using machine learning algorithms and medical data analysis.

## Features

✅ **User Authentication** - Secure login/registration with JWT tokens
✅ **Patient Management** - Add, update, and manage patient records
✅ **Machine Learning Risk Prediction** - Calculate disease risk using advanced algorithms
✅ **Multiple Disease Support** - Heart Disease, Diabetes, Stroke, Hypertension, Cancer, COPD, Alzheimer's, Kidney Disease
✅ **Interactive Dashboard** - Real-time risk assessments and visualizations
✅ **Responsive UI** - Modern React/TypeScript frontend with Tailwind CSS
✅ **RESTful API** - Complete backend API with Spring Boot
✅ **Database Management** - MySQL with JPA/Hibernate
✅ **Docker Support** - Easy deployment with Docker & Docker Compose

## Tech Stack

### Backend
- **Spring Boot 3.1.5** - Java framework
- **Spring Security** - Authentication & Authorization
- **Spring Data JPA** - Database ORM
- **MySQL 8.0** - Database
- **JWT** - Token-based authentication
- **Apache Commons Math** - Mathematical calculations
- **Smile Library** - Machine learning library
- **Maven** - Build tool

### Frontend
- **React 18.2** - UI library
- **TypeScript** - Type-safe JavaScript
- **Vite** - Build tool & dev server
- **Tailwind CSS** - Utility-first CSS
- **Axios** - HTTP client
- **React Router** - Client-side routing
- **Zustand** - State management
- **Chart.js** - Data visualization

## Project Structure

```
disease-risk-estimator/
├── src/
│   ├── main/
│   │   ├── java/com/disease/estimator/
│   │   │   ├── controller/        # REST Controllers
│   │   │   ├── service/           # Business Logic
│   │   │   ├── model/             # Entity Models
│   │   │   ├── repository/        # Data Access
│   │   │   ├── dto/               # Data Transfer Objects
│   │   │   ├── util/              # Utility Classes
│   │   │   └── DiseaseRiskEstimatorApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── frontend/
│   ├── src/
│   │   ├── api/                   # API Clients
│   │   ├── components/            # React Components
│   │   ├── pages/                 # Page Components
│   │   ├── store/                 # Zustand Store
│   │   ├── App.tsx
│   │   └── main.tsx
│   ├── index.html
│   ├── package.json
│   └── vite.config.ts
├── pom.xml                        # Maven Configuration
├── Dockerfile                     # Backend Docker Image
├── docker-compose.yml             # Docker Orchestration
└── README.md
```

## Installation & Setup

### Option 1: Docker (Recommended)

```bash
# Clone repository
git clone https://github.com/Bhargavi634/disease-risk-estimator.git
cd disease-risk-estimator

# Start all services
docker-compose up -d

# Access applications
# Frontend: http://localhost:3000
# Backend API: http://localhost:8080
# Database: localhost:3306
```

### Option 2: Local Development

#### Prerequisites
- Java 17+
- Maven 3.9+
- Node.js 18+
- MySQL 8.0+

#### Backend Setup

```bash
# Navigate to project root
cd disease-risk-estimator

# Create database
mysql -u root -p
CREATE DATABASE disease_estimator;
EXIT;

# Update application.properties
# Edit src/main/resources/application.properties
# Set your MySQL credentials

# Build and run
mvn clean install
mvn spring-boot:run
```

#### Frontend Setup

```bash
# Navigate to frontend directory
cd frontend

# Install dependencies
npm install

# Start development server
npm run dev

# Build for production
npm run build
```

## API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/register` - User registration

### Patients
- `POST /api/patients` - Create patient
- `GET /api/patients` - Get all patients (for current user)
- `GET /api/patients/{id}` - Get specific patient
- `PUT /api/patients/{id}` - Update patient
- `DELETE /api/patients/{id}` - Delete patient

### Risk Assessments
- `POST /api/assessments/calculate` - Calculate disease risk
- `GET /api/assessments/{id}` - Get specific assessment
- `GET /api/assessments/patient/{patientId}` - Get patient assessments
- `GET /api/assessments/disease/{diseaseType}` - Get assessments by disease type

## Disease Risk Calculation

The application uses multiple risk factors to calculate disease probability:

### Heart Disease
- Age, BMI, Blood Pressure
- Cholesterol Level, Glucose Level
- Smoking Status, Alcohol Consumption

### Diabetes
- Glucose Level, Age, BMI
- Blood Pressure, Cholesterol
- Lifestyle Factors

### Stroke
- Blood Pressure (primary factor)
- Age, Smoking Status
- Glucose Level, Cholesterol

### Hypertension
- Systolic Blood Pressure
- Age, BMI
- Lifestyle Factors

*Similar calculations for Cancer, COPD, Alzheimer's, and Kidney Disease*

## User Roles

- **Admin** - Full system access
- **Doctor** - Patient management and assessments
- **User** - Personal patient management

## Security Features

- JWT token-based authentication
- Password encryption with BCrypt
- CORS configuration
- Input validation
- SQL injection prevention via JPA

## Default Credentials (Development)

```
Email: admin@example.com
Password: admin123
```

## Database Schema

### Users Table
- User authentication and profile information

### Patients Table
- Patient demographics and health metrics
- Associated with user records

### Disease Risk Assessments Table
- Risk assessment results
- Disease type and risk score
- Risk factors and recommendations
- Linked to patient records

## Configuration

### Backend Configuration (application.properties)

```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/disease_estimator
spring.datasource.username=root
spring.datasource.password=root

# JWT
jwt.secret=YourSecretKeyHere
jwt.expiration=86400000
jwt.refresh-expiration=604800000
```

## Development

### Running Tests

```bash
# Backend tests
mvn test

# Frontend tests
cd frontend
npm run test
```

### Building for Production

```bash
# Backend
mvn clean package

# Frontend
cd frontend
npm run build
```

## Deployment

### Docker Deployment

```bash
# Build images
docker-compose build

# Run containers
docker-compose up -d

# View logs
docker-compose logs -f

# Stop services
docker-compose down
```

### AWS Deployment (Example)
1. Push Docker image to ECR
2. Deploy to ECS or EC2
3. Configure RDS for MySQL
4. Set up CloudFront for frontend CDN

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the Apache License 2.0 - see LICENSE file for details.

## Future Enhancements

- [ ] Advanced ML models (Random Forest, Neural Networks)
- [ ] Patient appointment scheduling
- [ ] Medical report generation (PDF)
- [ ] Real-time notifications
- [ ] Mobile app (React Native)
- [ ] Data analytics dashboard
- [ ] Integration with health devices
- [ ] Multi-language support

## Support

For issues or questions, please open an issue on GitHub or contact the development team.

## Contact

**Bhargavi634**
- GitHub: [@Bhargavi634](https://github.com/Bhargavi634)
- Email: bhargavi582344@gmail.com

---

**Happy Coding! 🚀**
