# VIT Result System

A simple semester result system for storing student marks and calculating total, percentage, and grade.

## Technologies

- Frontend: HTML, CSS, JavaScript
- Backend: Spring Boot with Java 17
- Database: MySQL 8
- Build tool: Maven

## Database Setup

Create the database in MySQL:

```sql
CREATE DATABASE vit_result;
```

The default backend configuration uses:

- Username: `root`
- Password: `root`
- Database: `vit_result`

## Run the Backend

Open PowerShell in the backend folder:

```powershell
cd "C:\Users\Admin\Documents\WT_CS_55_H\lab5\vit-result-system\backend"
mvn clean install
mvn spring-boot:run
```

The backend runs at:

```text
http://localhost:8080
```

## Test the API

```powershell
$body = @{
    regNo = "22BCE1234"
    name = "Test Student"
    javaMse = 25
    javaEse = 65
    dbmsMse = 24
    dbmsEse = 64
    osMse = 23
    osEse = 63
    cnMse = 22
    cnEse = 62
} | ConvertTo-Json

Invoke-RestMethod `
    -Uri "http://localhost:8080/api/student" `
    -Method Post `
    -ContentType "application/json" `
    -Body $body
```

## Run the Frontend

Open `frontend/index.html` with the VS Code **Live Server** extension.

The frontend usually runs at:

```text
http://127.0.0.1:5500
```

## Project Structure

```text
vit-result-system/
├── backend/
│   ├── pom.xml
│   └── src/main/
└── frontend/
    ├── index.html
    ├── css/style.css
    └── js/script.js
```
