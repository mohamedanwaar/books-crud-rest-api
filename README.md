# Books CRUD REST API - Learning Project 📚

This is a **learning project** I created as part of my Java development journey to practice and apply Spring Boot concepts, REST API development, and backend fundamentals.

## 🎯 Learning Objectives

Through this project, I practiced and learned:
- Building REST APIs with Spring Boot
- JPA/Hibernate for database operations
- Creating layered architecture (Controller → Service → Repository)
- Exception handling and custom validations
- Dependency injection with Spring
- CRUD operations implementation
- Database entity design and relationships

## 🚀 Technologies Used

- **Java 17** - Core programming language
- **Spring Boot 3.5.4** - Framework for rapid application development
- **Spring Data JPA** - Database abstraction layer
- **H2 Database** - In-memory database for development
- **Maven** - Dependency management and build tool

## 📖 Project Structure

```
src/main/java/org/example/bookscrudrestapi/
├── Entity/
│   └── Books.java                 # Book entity with JPA annotations
├── Repository/
│   └── BooksRepo.java            # Data access layer
├── Service/
│   ├── BookService.java          # Service interface
│   └── BookServiceImp.java       # Service implementation
├── controllers/
│   └── Controller.java           # REST endpoints
├── ExceptionHandling/
│   ├── BookException.java        # Custom exception
│   ├── ExceptionAdvice.java      # Global exception handler
│   └── ExceptionResponse.java    # Exception response model
├── Validation/
│   ├── BookValidator.java        # Validator interface
│   └── BookValidatorImp.java     # Validation logic
└── BooksCrudRestApiApplication.java # Main application class
```

## 📋 Book Entity Features

The Books entity includes:
- `id` - Auto-generated primary key
- `bookName` - Name of the book
- `authorName` - Author of the book
- `quantity` - Number of copies available
- `price` - Book price
- `inDate` - Date when book was added

## 🔗 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/books` | Get all books |
| GET | `/api/books/{id}` | Get book by ID |
| POST | `/api/books` | Add new book |
| PUT | `/api/books/{id}` | Update existing book |
| DELETE | `/api/books/{id}` | Delete book |

## 🛠️ How to Run

### Prerequisites
- Java 17 or higher
- Maven

### Steps
1. **Clone the repository:**
   ```bash
   git clone <your-repo-url>
   cd BooksCrudRestAPI
   ```

2. **Run the application:**
   ```bash
   ./mvnw spring-boot:run
   ```
   Or on Windows:
   ```bash
   mvnw.cmd spring-boot:run
   ```

3. **Access the API:**
   - Base URL: `http://localhost:8080`
   - Test endpoint: `http://localhost:8080/api/hello`

## 🧪 Testing the API

You can test the API using tools like:
- **Postman** - For GUI-based testing
- **curl** - For command-line testing
- **Browser** - For GET requests

### Example API Calls:

**Get all books:**
```bash
curl -X GET http://localhost:8080/api/books
```

**Add a new book:**
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{
    "bookName": "Spring Boot in Action",
    "authorName": "Craig Walls",
    "quantity": 5,
    "price": 29.99,
    "inDate": "2024-01-15"
  }'
```

## 🎓 What I Learned

- **Spring Boot Architecture**: Understanding the auto-configuration and starter dependencies
- **REST API Design**: Creating RESTful endpoints following best practices
- **Database Integration**: Using JPA annotations and repository pattern
- **Error Handling**: Implementing global exception handling with @ControllerAdvice
- **Validation**: Creating custom validation logic for business rules
- **Dependency Injection**: Using @Autowired and constructor injection
- **Layered Architecture**: Separating concerns across different layers

## 🔧 Database Configuration

Currently using H2 in-memory database. The configuration can be found in `application.properties`. For production, you can easily switch to MySQL, PostgreSQL, or other databases by updating the configuration.

## 📝 Notes

This project is part of my Java learning journey. The code may not be production-ready but serves as a practical exercise to understand Spring Boot fundamentals and REST API development patterns.

---

*Created as part of my Java learning journey - feel free to explore and provide feedback!*
