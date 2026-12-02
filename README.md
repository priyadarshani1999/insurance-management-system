#### Insurance Company Management System

###### 

###### A backend application developed using Java 17 and Spring Boot to manage insurance company customer and user records through RESTful APIs, with MongoDB for data storage.

###### 

###### Technologies Used

###### 

###### \- Java 17

###### \- Spring Boot 3.5.x

###### \- Spring Data MongoDB

###### \- MongoDB

###### \- Maven

###### \- REST APIs

###### \- Git \& GitHub

###### 

###### Features Implemented

###### 

###### 1\. Customer Management

###### 

###### \- Create customer records

###### \- Retrieve customer details

###### \- Update existing customer information

###### \- Delete customer records

###### 

###### 2\. User Management

###### 

###### \- Create user records

###### \- Retrieve user details

###### \- Update user information

###### \- Delete user records

###### 

###### 3\. Exception Handling

###### 

###### \- Custom exception classes

###### \- Global exception handling

###### \- User-related exception handling

###### 

###### Project Structure

###### 

###### Insurance\_company

###### │

###### ├── src/main/java

###### │   └── com/example/demo

###### │       ├── controller

###### │       ├── document

###### │       ├── entity

###### │       ├── exception

###### │       ├── repository

###### │       ├── service

###### │       └── InsuranceCompanyApplication.java

###### │

###### ├── src/main/resources

###### │   └── application.properties

###### │

###### ├── src/test/java

###### ├── pom.xml

###### └── README.md

###### 

###### Prerequisites

###### 

###### Make sure you have installed:

###### 

###### \- JDK 17

###### \- Maven

###### \- MongoDB Server

###### \- MongoDB Compass (optional)

###### \- Postman (for API testing)

###### 

###### Configuration

###### 

###### Configure your MongoDB connection in "application.properties":

###### 

###### spring.data.mongodb.uri=mongodb://localhost:27017/your\_database\_name

###### server.port=8082

###### 

###### Replace "your\_database\_name" with your database name.

###### 

###### How to Run the Project

###### 

###### 1\. Clone the repository

###### 

###### git clone YOUR\_GITHUB\_REPOSITORY\_URL

###### 

###### 2\. Navigate to the project directory

###### 

###### cd Insurance\_company

###### 

###### 3\. Build the project

###### 

###### mvn clean install

###### 

###### 4\. Run the application

###### 

###### mvn spring-boot:run

###### 

###### The application will start on:

###### 

###### "http://localhost:8082"

###### 

###### API Testing

###### 

###### You can test the Customer and User CRUD REST APIs using Postman.

###### 

###### API operations include:

###### 

###### \- POST – Create records

###### \- GET – Retrieve records

###### \- PUT – Update records

###### \- DELETE – Delete records

###### 

###### Refer to the controller classes for the exact endpoint mappings.

###### 

###### Future Enhancements

###### 

###### \- Spring Security and JWT Authentication

###### \- Role-based Authorization

###### \- Additional Insurance Policy Management

###### \- Claims Management

###### \- Microservices Architecture

###### 

###### Developer

###### 

###### Java Backend Developer

###### 

###### Technologies: Java | Spring Boot | MongoDB | REST APIs

###### 

###### GitHub: "My GitHub Profile" (https://github.com/priyadarshani1999)

