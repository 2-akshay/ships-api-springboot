# Ships API - Spring Boot + Hibernate

## Tech Stack
- Java
- Spring Boot
- Hibernate
- MySQL (or H2 if you used in-memory)

## How to Run
1. Clone the repository  
   `git clone <repo-link>`

2. Open in any IDE (IntelliJ / Eclipse / VS Code)

3. Run with Maven  
   `mvn spring-boot:run`

4. Application will start on  
   `http://localhost:8080`

## API Endpoints
- GET /ships → Get all ships  
- POST /ships → Add new ship  
- GET /ships/{id} → Get ship by ID  
- PUT /ships/{id} → Update ship by ID  
- DELETE /ships/{id} → Delete ship by ID  

## Postman
- Postman collection file is included in repo as `ShipsAPI.postman_collection.json`.
