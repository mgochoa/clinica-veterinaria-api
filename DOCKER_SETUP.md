# Veterinaria API - Docker Setup Guide

## Prerequisites
- Docker and Docker Compose installed on your system

## Quick Start

### 1. Start the MySQL database container

```bash
docker-compose up -d
```

This will:
- Create and start a MySQL 8.0 container
- Initialize the database with the schema and sample data
- Expose MySQL on port 3306

### 2. Verify the database is running

```bash
docker-compose ps
```

You should see the `veterinaria_db` container in a healthy state.

### 3. Run the Spring Boot application

```bash
cd app
./mvnw spring-boot:run
```

The application will connect to the MySQL database at `localhost:3306` using credentials:
- Username: `root`
- Password: `root`
- Database: `veterinaria_db`

### 4. Access the API

- **API Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

## Database Schema

The initialization script creates three main tables:

### **duenos** (Owners)
- id: Auto-incrementing primary key
- nombre: Owner's full name
- documento_identidad: ID document number
- telefono: Phone number
- email: Email address
- direccion: Address
- fecha_registro: Registration timestamp

### **mascotas** (Pets)
- id: Auto-incrementing primary key
- nombre: Pet name
- especie: Species (Dog, Cat, etc.)
- raza: Breed
- edad: Age (in years)
- fecha_nacimiento: Date of birth
- sexo: Gender (MACHO/HEMBRA)
- color: Color
- peso: Weight (in kg)
- dueno_id: Foreign key to owner
- fecha_registro: Registration date

### **citas** (Appointments)
- id: Auto-incrementing primary key
- fecha_hora: Appointment date and time
- motivo: Reason for visit
- estado: Status (PROGRAMADA, EN_PROCESO, COMPLETADA, CANCELADA)
- notas: Additional notes
- mascota_id: Foreign key to pet
- fecha_creacion: Creation timestamp

## Sample Data

The script includes sample data for:
- 3 owners
- 4 pets
- 3 appointments

## Useful Docker Commands

### View database logs
```bash
docker-compose logs -f mysql
```

### Connect to the database directly
```bash
docker exec -it veterinaria_db mysql -u root -p veterinaria_db
```
(When prompted for password, enter: `root`)

### Stop the database
```bash
docker-compose down
```

### Stop and remove all data
```bash
docker-compose down -v
```

### Rebuild the container
```bash
docker-compose up -d --build
```

## Troubleshooting

### "Connection refused" error
- Ensure Docker is running
- Wait a few seconds for MySQL to start (check health with `docker-compose ps`)
- Verify port 3306 is not in use by another service

### "Database already exists" error
- This is normal on first run. The tables will be created properly.

### Need to reset the database
```bash
docker-compose down -v
docker-compose up -d
```
