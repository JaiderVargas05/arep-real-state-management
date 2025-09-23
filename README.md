# Property CRUD — Spring Boot + MySQL (API + UI on the same server)

A **Property CRUD** application with a **static HTML+JS** frontend served by **Spring Boot** and a **REST API** to create, list, update, and delete properties. Database: **MySQL**.

---

## 1) Project Summary

- **Goal**: manage real estate properties.
- **Functionality**: Create/Read/Update/Delete, **pagination**, **search/filtering**, validations, feedback.
- **UI**: `index.html` (form + table) served at `/`.
- **API**: `/api/properties` (Fetch API from the UI).

---

## 2) System Architecture

```
+-----------------+             +----------------------------+            +-------------------+
|  Browser (UI)   | <-- Fetch ->|  Spring Boot (API + Static)| <-- JPA -->|  MySQL             |
|  index.html     |             |  /api/properties           |            |  properties table  |
+-----------------+             +----------------------------+            +-------------------+
```
- **Frontend**: `src/main/resources/static/index.html` (served by Spring at `/`).
- **Backend**: Spring Web + Validation + Data JPA.
- **DB**: MySQL.

**Endpoints**
- `POST /api/properties`
- `GET /api/properties` (filters: `address`, `minPrice`, `maxPrice`, `minSize`, `maxSize`, `page`, `size`)
- `GET /api/properties/{id}`
- `PUT /api/properties/{id}`
- `DELETE /api/properties/{id}`

---

## 3) Class Design

```
PropertyController  --->  PropertyService  --->  PropertyRepository (JPA)  --->  MySQL
       ^                       |                       ^
       |                       |                       |
       |                 ResourceNotFoundException  GlobalExceptionHandler
```

- **Property** (`model`): JPA entity (id, address, price, size, description).
- **PropertyRepository** (`repository`): `JpaRepository<Property, Long>` + paginated search.
- **PropertyService** (`service`): business logic (CRUD + search).
- **PropertyController** (`controller`): REST endpoints.
- **ResourceNotFoundException** (`exception`).

---

## 4) Getting Started (Local)

**Requirements**
```
Java 21+
Maven 3.9+
MySQL 8.x
```

**Local DB config** (`src/main/resources/application.properties`)
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/properties?createDatabaseIfNotExist=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
```

**Build & Run**
```bash
git clone https://github.com/JaiderVargas05/arep-real-state-management.git
mvn -DskipTests package
java -cp "target/classes;target/dependency/*" co.edu.escuelaing.real_state_management.RealStateManagementApplication
# UI:  http://localhost:8080/
# API: http://localhost:8080/api/properties
```

---

## 5) Docker (Image + Local run)

**Dockerfile**
```dockerfile
FROM openjdk:21

WORKDIR /usrapp/bin

ENV PORT=8080

COPY /target/classes /usrapp/bin/classes
COPY /target/dependency /usrapp/bin/dependency
COPY src/main/resources/ /usrapp/bin/classes/

CMD ["java","-cp","./classes:./dependency/*","co.edu.escuelaing.real_state_management.RealStateManagementApplication"]
```


**docker-compose**
```yaml
version: '2'
services:
  web:
    build:
      context: .
      dockerfile: Dockerfile
    container_name: web
    ports:
      - "8087:8080"
```

**Build & run**
```bash
docker build -t ditovargas2005/properties-arep:latest .
docker run -d -p 34000:8080 --name firstdockerproperties ditovargas2005/properties-arep:latest
```

---

## 6) Deployment — AWS (EC2)

**MySQL**
1. Create MySQL 8.x and open **3306** **only** from the EC2’s SG.
2. Save the endpoint, DB name, username, and password.



**EC2**
```bash
# Amazon Linux 2023
sudo yum update -y
sudo yum install docker
sudo service docker start
sudo usermod -a -G docker ec2-user

docker pull ditovargas2005/properties-arep:latest
docker run -d -p 42000:8080 --name firstdockerpropertiesaws ditovargas2005/properties-arep:latest
```

---

## 7) Screenshots


Create

<img width="1536" height="776" alt="image" src="https://github.com/user-attachments/assets/cdfbf31a-db69-456a-8801-09e18e07c283" />
 
Update

<img width="1505" height="776" alt="image" src="https://github.com/user-attachments/assets/b546f8df-078a-4647-96cc-96eb91e72029" />

List

<img width="1547" height="356" alt="image" src="https://github.com/user-attachments/assets/ce2f6bfe-fba8-44e7-8536-7d7a3a0f8bee" />

Delete

<img width="1706" height="333" alt="image" src="https://github.com/user-attachments/assets/f7a1f170-ed48-47a9-b18e-af24d8ddb211" />

Connection with database

<img width="725" height="414" alt="image" src="https://github.com/user-attachments/assets/bf675b27-e66b-419b-a13d-d7b1e07aef00" />


---

## 8) Built With
- Spring Boot 3 (Web, Validation, Data JPA)
- Java 21
- MySQL 8
- Docker, AWS (EC2)

## 9) Authors
- Jaider Vargas — *Initial work*
