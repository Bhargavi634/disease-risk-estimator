# Database Schema

## Overview

The Disease Risk Estimator uses a relational MySQL database with three main entities:

```
┌─────────────────┐
│     Users       │
├─────────────────┤
│ id (PK)         │
│ email (UNQ)     │
│ password        │
│ firstName       │
│ lastName        │
│ role            │
│ isActive        │
│ createdAt       │
│ updatedAt       │
└────────┬────────┘
         │ 1:N
         │
┌────────▼────────┐
│    Patients     │
├─────────────────┤
│ id (PK)         │
│ userId (FK)     │
│ patientName     │
│ age             │
│ gender          │
│ dateOfBirth     │
│ height          │
│ weight          │
│ bloodPressureSystolic   │
│ bloodPressureDiastolic  │
│ cholesterolLevel        │
│ glucoseLevel            │
│ smokingStatus           │
│ alcoholConsumption      │
│ medicalHistory          │
│ familyHistory           │
│ createdAt       │
│ updatedAt       │
└────────┬────────┘
         │ 1:N
         │
┌────────▼──────────────────┐
│ DiseaseRiskAssessments    │
├───────────────────────────┤
│ id (PK)                   │
│ patientId (FK)            │
│ diseaseType               │
│ riskScore                 │
│ riskLevel                 │
│ riskFactors               │
│ recommendations           │
│ assessmentDate            │
│ notes                     │
└───────────────────────────┘
```

## Table Definitions

### Users Table

```sql
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    role ENUM('ADMIN', 'USER', 'DOCTOR') NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_email (email),
    INDEX idx_role (role)
);
```

**Purpose**: Stores user accounts and authentication credentials

**Columns**:
- `id`: Unique identifier
- `email`: Login email (unique)
- `password`: Encrypted password
- `first_name`, `last_name`: User full name
- `role`: User role for authorization
- `is_active`: Account status
- `created_at`, `updated_at`: Audit timestamps

### Patients Table

```sql
CREATE TABLE patients (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    patient_name VARCHAR(255) NOT NULL,
    age INT NOT NULL,
    gender ENUM('MALE', 'FEMALE', 'OTHER') NOT NULL,
    date_of_birth DATE NOT NULL,
    height DOUBLE NOT NULL,
    weight DOUBLE NOT NULL,
    blood_pressure_systolic DOUBLE NOT NULL,
    blood_pressure_diastolic DOUBLE NOT NULL,
    cholesterol_level DOUBLE NOT NULL,
    glucose_level DOUBLE NOT NULL,
    smoking_status ENUM('NEVER', 'FORMER', 'CURRENT') NOT NULL,
    alcohol_consumption ENUM('NONE', 'MODERATE', 'HEAVY') NOT NULL,
    medical_history LONGTEXT NOT NULL,
    family_history LONGTEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id),
    INDEX idx_user_id (user_id),
    INDEX idx_created_at (created_at)
);
```

**Purpose**: Stores patient health information and demographics

**Columns**:
- `id`: Unique patient identifier
- `user_id`: Reference to owning user
- `patient_name`: Patient's full name
- `age`: Age in years
- `gender`: Gender designation
- `date_of_birth`: Birth date
- `height`: Height in centimeters
- `weight`: Weight in kilograms
- `blood_pressure_systolic`: Systolic BP in mmHg
- `blood_pressure_diastolic`: Diastolic BP in mmHg
- `cholesterol_level`: Total cholesterol in mg/dL
- `glucose_level`: Fasting glucose in mg/dL
- `smoking_status`: Current/former/never smoker
- `alcohol_consumption`: Level of alcohol consumption
- `medical_history`: Text field for medical conditions
- `family_history`: Text field for hereditary conditions
- `created_at`, `updated_at`: Audit timestamps

### DiseaseRiskAssessments Table

```sql
CREATE TABLE disease_risk_assessments (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    patient_id BIGINT NOT NULL,
    disease_type ENUM(
        'HEART_DISEASE',
        'DIABETES',
        'STROKE',
        'HYPERTENSION',
        'CANCER',
        'COPD',
        'ALZHEIMERS',
        'KIDNEY_DISEASE'
    ) NOT NULL,
    risk_score DOUBLE NOT NULL,
    risk_level ENUM('LOW', 'MEDIUM', 'HIGH', 'CRITICAL') NOT NULL,
    risk_factors LONGTEXT,
    recommendations LONGTEXT,
    assessment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    notes LONGTEXT,
    FOREIGN KEY (patient_id) REFERENCES patients(id),
    INDEX idx_patient_id (patient_id),
    INDEX idx_disease_type (disease_type),
    INDEX idx_assessment_date (assessment_date),
    INDEX idx_risk_level (risk_level)
);
```

**Purpose**: Stores disease risk assessment results

**Columns**:
- `id`: Unique assessment identifier
- `patient_id`: Reference to patient
- `disease_type`: Type of disease assessed
- `risk_score`: Calculated risk percentage (0-100)
- `risk_level`: Categorical risk level
- `risk_factors`: Comma-separated list of identified risk factors
- `recommendations`: Health recommendations
- `assessment_date`: When assessment was performed
- `notes`: Additional clinical notes

## Relationships

### User → Patient (1:N)
- A user can have multiple patients
- Each patient belongs to one user
- Enforced with foreign key `users.id`

### Patient → Assessment (1:N)
- A patient can have multiple risk assessments
- Multiple assessments for same disease type possible
- Enforced with foreign key `patients.id`

## Indexes

The following indexes are created for query performance:

```sql
-- Users
INDEX idx_email (email)              -- Fast login lookup
INDEX idx_role (role)                -- Fast role-based queries

-- Patients
INDEX idx_user_id (user_id)          -- Fast patient lookup by user
INDEX idx_created_at (created_at)    -- Time-range queries

-- Assessments
INDEX idx_patient_id (patient_id)    -- Fast assessment lookup
INDEX idx_disease_type (disease_type) -- Fast disease queries
INDEX idx_assessment_date (assessment_date) -- Time-based queries
INDEX idx_risk_level (risk_level)    -- Filter by risk level
```

## Data Types

| Type | Usage |
|------|-------|
| `BIGINT` | Primary/Foreign keys for scalability |
| `VARCHAR(255)` | Short strings (email, names) |
| `LONGTEXT` | Long text (history, recommendations) |
| `DOUBLE` | Health metrics (weight, BP, cholesterol) |
| `DATE` | Date of birth |
| `TIMESTAMP` | Audit trails |
| `ENUM` | Fixed categorical values |
| `BOOLEAN` | Status flags |

## Constraints

### Primary Keys
- All tables have `id` as primary key
- Auto-increment for sequential IDs

### Foreign Keys
- `patients.user_id` → `users.id`
- `assessments.patient_id` → `patients.id`

### Unique Constraints
- `users.email` - Ensures unique email per user

### Not Null Constraints
- All health metrics are required
- User credentials are required
- Patient demographics are required

## Performance Considerations

1. **Indexing Strategy**
   - Indexes on foreign keys for JOIN operations
   - Indexes on frequently filtered columns
   - Composite indexes for common query patterns

2. **Partitioning (Future)**
   - Consider partitioning `assessments` by disease_type
   - Time-based partitioning for historical data

3. **Archival**
   - Old assessments can be archived to separate tables
   - Improves query performance on active data

## Sample Queries

```sql
-- Get all patients for a user
SELECT * FROM patients WHERE user_id = ?;

-- Get all assessments for a patient
SELECT * FROM disease_risk_assessments WHERE patient_id = ?;

-- Find high-risk assessments
SELECT * FROM disease_risk_assessments 
WHERE risk_level IN ('HIGH', 'CRITICAL');

-- Get recent assessments by disease type
SELECT * FROM disease_risk_assessments 
WHERE disease_type = ? 
ORDER BY assessment_date DESC 
LIMIT 10;

-- Patient with average risk scores
SELECT p.patient_name, 
       AVG(a.risk_score) as avg_risk
FROM patients p
LEFT JOIN disease_risk_assessments a ON p.id = a.patient_id
GROUP BY p.id;
```

## Backup & Recovery

```bash
# Backup database
mysqldump -u root -p disease_estimator > backup.sql

# Restore database
mysql -u root -p disease_estimator < backup.sql
```

## Migration & Updates

JPA/Hibernate handles schema management with `spring.jpa.hibernate.ddl-auto=update`

For production:
```
spring.jpa.hibernate.ddl-auto=validate
```

Use Flyway or Liquibase for versioned migrations.
