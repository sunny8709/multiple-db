# Multiple Database Configuration

This Spring Boot application is configured to use two separate databases:

## Database Configuration

### H2 Database (In-Memory) - For Patients
- **Entity**: `Patient.java`
- **Repository**: `PatientRepository.java` (in `repository.h2` package)
- **Service**: `PatientService.java` and `PatientServiceImpl.java`
- **Controller**: `PatientController.java`
- **Database URL**: `jdbc:h2:mem:patientdb`
- **Console**: Available at `http://localhost:8080/h2-console`

### MySQL Database - For Doctors
- **Entity**: `Doctor.java`
- **Repository**: `DoctorRepository.java` (in `repository.mysql` package)
- **Service**: `DoctorService.java` and `DoctorServiceImpl.java`
- **Controller**: `DoctorController.java`
- **Database URL**: `jdbc:mysql://localhost:3306/doctordb`

## API Endpoints

### Patient Endpoints (H2 Database)
- `GET /patients` - Get all patients
- `GET /patients/get/{id}` - Get patient by ID
- `POST /patients/post` - Create new patient
- `PUT /patients/update/{id}` - Update patient
- `DELETE /patients/del/{id}` - Delete patient
- `GET /patients/get/count` - Get patient count

### Doctor Endpoints (MySQL Database)
- `GET /doctors` - Get all doctors
- `GET /doctors/get/{id}` - Get doctor by ID
- `POST /doctors/post` - Create new doctor
- `PUT /doctors/update/{id}` - Update doctor
- `DELETE /doctors/del/{id}` - Delete doctor
- `GET /doctors/get/count` - Get doctor count

## Sample JSON Payloads

### Patient (H2)
```json
{
  "patientName": "John Doe",
  "patientAddress": "123 Main St",
  "patientEmail": "john.doe@email.com",
  "patientPhone": 1234567890,
  "patientGender": "Male",
  "patientAge": 30,
  "symptoms": "Fever, Headache"
}
```

### Doctor (MySQL)
```json
{
  "doctorName": "Dr. Smith",
  "doctorSpecialist": "Cardiology",
  "doctorPhoneNumber": 9876543210
}
```

## Prerequisites

1. **MySQL Setup**: Make sure MySQL is running on localhost:3306
2. **Database Creation**: The MySQL database `doctordb` will be created automatically
3. **MySQL Credentials**: Update the credentials in `application.properties` if needed

## How It Works

1. **H2Config.java**: Configures H2 database connection and JPA settings for Patient entities
2. **MySqlConfig.java**: Configures MySQL database connection and JPA settings for Doctor entities
3. **Repository Packages**: 
   - `repository.h2` - Contains repositories that use H2 database
   - `repository.mysql` - Contains repositories that use MySQL database
4. **Entity Scanning**: Each configuration scans for entities in the `entity` package but routes them to appropriate databases based on repository package structure

## Testing

1. Start the application: `./mvnw spring-boot:run`
2. Access H2 Console: `http://localhost:8080/h2-console`
   - JDBC URL: `jdbc:h2:mem:patientdb`
   - Username: `sa`
   - Password: (leave empty)
3. Test endpoints using Postman or curl
4. Verify data is stored in respective databases