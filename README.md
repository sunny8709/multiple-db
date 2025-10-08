# Hospital Management System - Multiple Database

A Spring Boot application demonstrating multiple database configuration with H2 (in-memory) for patients and MySQL for doctors.

## Features

- **Dual Database Setup**: H2 for patients, MySQL for doctors
- **Unified Controller**: Single API endpoint for all hospital operations
- **Connected Registration**: Patient registration shows available doctors
- **H2 Console**: Web interface for H2 database management
- **RESTful APIs**: Complete CRUD operations for both entities

## Tech Stack

- **Backend**: Spring Boot 3.x
- **Databases**: H2 (in-memory), MySQL
- **ORM**: Spring Data JPA
- **Build Tool**: Maven
- **Java Version**: 17+

## Database Configuration

### H2 Database (Patients)
- **URL**: `jdbc:h2:mem:patientdb`
- **Console**: `http://localhost:8082/h2-console`
- **Username**: `sa`
- **Password**: (empty)

### MySQL Database (Doctors)
- **URL**: `jdbc:mysql://localhost:3306/doctordb`
- **Username**: `root`
- **Password**: `S@s@1234`

## API Endpoints

### Patients
- `GET /hospital/patients` - Get all patients
- `POST /hospital/patients` - Register patient + get available doctors
- `GET /hospital/patients/{id}` - Get specific patient
- `PUT /hospital/patients/{id}` - Update patient
- `DELETE /hospital/patients/{id}` - Delete patient

### Doctors
- `GET /hospital/doctors` - Get all doctors
- `POST /hospital/doctors` - Add new doctor
- `GET /hospital/doctors/{id}` - Get specific doctor
- `PUT /hospital/doctors/{id}` - Update doctor
- `DELETE /hospital/doctors/{id}` - Delete doctor

### Dashboard
- `GET /hospital/dashboard` - Get complete overview
- `GET /hospital/doctors/by-specialist/{specialist}` - Find doctors by specialty

## Getting Started

### Prerequisites
- Java 17+
- Maven 3.6+
- MySQL Server

### Installation

1. Clone the repository
```bash
git clone <repository-url>
cd multiple-db
```

2. Configure MySQL database
```sql
CREATE DATABASE doctordb;
```

3. Update database credentials in `application.properties` if needed

4. Run the application
```bash
mvn spring-boot:run
```

5. Access the application at `http://localhost:8082`

## Usage Examples

### Register a Patient
```bash
POST /hospital/patients
{
    "patientName": "John Doe",
    "patientEmail": "john@email.com",
    "patientPhone": 1234567890,
    "patientAge": 30,
    "symptoms": "Fever"
}
```

### Add a Doctor
```bash
POST /hospital/doctors
{
    "doctor_name": "Dr. Smith",
    "doctor_specialist": "Cardiology",
    "doctor_phone_number": 9876543210
}
```

## Project Structure

```
src/
├── main/
│   ├── java/com/example/multiple_db/
│   │   ├── controller/
│   │   │   └── HospitalController.java
│   │   ├── entity/
│   │   │   ├── h2/Patient.java
│   │   │   └── mysql/Doctor.java
│   │   ├── repository/
│   │   │   ├── h2/PatientRepository.java
│   │   │   └── mysql/DoctorRepository.java
│   │   ├── service/
│   │   └── MultipleDbApplication.java
│   └── resources/
│       └── application.properties
```

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License.