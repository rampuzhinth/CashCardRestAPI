CashCard REST API

A simple REST API built with Java and Spring Boot to practice CRUD operations, layered architecture, JPA, validation, exception handling, and Spring Security.

Tech Stack

* Java 17
* Spring Boot
* Spring Web
* Spring Data JPA
* Spring Security
* H2 Database
* Maven
* JUnit & MockMvc

Architecture

Controller
    ↓
Service
    ↓
Repository
    ↓
H2 Database

API Endpoints

Method	Endpoint	Description
GET	/cashcards	Get all cards
GET	/cashcards/{id}	Get card by ID
POST	/cashcards	Create card
PUT	/cashcards/{id}	Update card
DELETE	/cashcards/{id}	Delete card

Authentication

HTTP Basic Authentication:

Username: ram
Password: password

Run Locally

Clone the repository:

git clone <https://github.com/rampuzhinth/CashCardRestAPI>
cd cashcard

Build:

mvn clean install

Run:

mvn spring-boot:run

API:

http://localhost:8080

Example Request

POST /cashcards
{
  "amount": 100.50,
  "owner": "Ram"
}

H2 Console

http://localhost:8080/h2-console

What I Learned

* REST API development
* CRUD operations
* Spring Boot architecture
* Spring Data JPA
* DTO & validation
* Exception handling
* Spring Security
* API testing with JUnit & MockMvc
