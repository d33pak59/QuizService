# Quiz Service 

Quiz Service is a Spring Boot–based microservice responsible for managing quizzes in the Quiz Application system. It handles quiz creation, retrieval, and communication with other services.

##  Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Eureka Client
- OpenFeign
- REST APIs

##  Features
- Create Quiz
- Get Quiz by ID
- Get All Quizzes
- Fetch Questions from Question Service
- Service Registration with Eureka

##  Service Registration
This service is registered with Eureka Server for service discovery.

##  Run the Service
```bash
mvn clean install
mvn spring-boot:run
