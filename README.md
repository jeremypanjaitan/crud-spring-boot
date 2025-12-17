# Book Management CRUD Application

A Spring Boot CRUD application for managing books with authentication, built using a clean 3-layer architecture.

## Features

- **CRUD Operations**: Create, Read, Update, Delete books
- **Authentication**: Spring Security with form-based login
- **In-Memory Database**: H2 database for data persistence
- **Modern UI**: Thymeleaf templates with Tailwind CSS
- **3-Layer Architecture**: Clear separation of concerns (Controller → Service → Repository)

## Architecture

### Layer Structure

```
┌─────────────────────────────────────────┐
│  Controller Layer (Presentation)        │
│  - BookController                       │
│  - AuthController                       │
└──────────────┬──────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────┐
│  Service Layer (Business Logic)         │
│  - BookService                          │
│  - CustomUserDetailsService             │
└──────────────┬──────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────┐
│  Repository Layer (Data Access)         │
│  - BookRepository                       │
│  - UserRepository                       │
└──────────────┬──────────────────────────┘
               │
               ▼
         H2 Database
```

## Technology Stack

- **Java 17**
- **Spring Boot 4.0.0**
- **Spring Security** - Form-based authentication
- **Spring Data JPA** - Database operations
- **H2 Database** - In-memory database
- **Thymeleaf** - Template engine
- **Tailwind CSS** - Styling (via CDN)
- **Gradle** - Build tool

## Getting Started

### Prerequisites

- Java 17 or higher
- Gradle (included via wrapper)

### Running the Application

1. **Build the application:**
   ```bash
   ./gradlew clean build
   ```

2. **Run the application:**
   ```bash
   ./gradlew bootRun
   ```

3. **Access the application:**
   - Open your browser and navigate to: `http://localhost:8080`
   - You'll be redirected to the login page

### Login Credentials

The application comes with pre-seeded users:

- **Admin User:**
  - Username: `admin`
  - Password: `admin`

- **Regular User:**
  - Username: `user`
  - Password: `user`

### Pre-seeded Books

The application starts with 5 sample books:
- Clean Code by Robert C. Martin
- The Pragmatic Programmer by Andrew Hunt, David Thomas
- Design Patterns by Erich Gamma, et al.
- Refactoring by Martin Fowler
- Domain-Driven Design by Eric Evans

## Features in Detail

### Book Management
- **List Books**: View all books in a table format
- **Add Book**: Create new book entries with title, author, ISBN, and published date
- **Edit Book**: Update existing book information
- **Delete Book**: Remove books with confirmation
- **ISBN Validation**: Ensures unique ISBN for each book

### Security
- Form-based authentication
- Password encryption with BCrypt
- Session management
- Logout functionality
- Authenticated users are automatically redirected to the books page when accessing `/login`
- Root path (`/`) redirects to books page

### User Interface
- Responsive design with Tailwind CSS
- Clean and modern interface
- Success/error messages for user actions
- Confirmation dialogs for destructive actions

## Database Access

The H2 Console is available for debugging:
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:bookdb`
- Username: `sa`
- Password: (leave empty)

## Project Structure

```
src/main/java/com/jeremypanjaitan/crudspringboot/
├── config/
│   ├── SecurityConfig.java          # Spring Security configuration
│   └── DataSeeder.java              # Database seeding
├── model/
│   ├── Book.java                    # Book entity
│   └── User.java                    # User entity
├── repository/
│   ├── BookRepository.java          # Book data access
│   └── UserRepository.java          # User data access
├── service/
│   ├── BookService.java             # Book business logic
│   └── CustomUserDetailsService.java # Authentication logic
├── controller/
│   ├── AuthController.java          # Authentication endpoints
│   └── BookController.java          # Book CRUD endpoints
└── CrudSpringBootApplication.java   # Main application class

src/main/resources/
├── templates/
│   ├── login.html                   # Login page
│   └── books/
│       ├── list.html                # Books listing page
│       └── form.html                # Book create/edit form
└── application.properties           # Application configuration
```

## API Endpoints

### Authentication
- `GET /login` - Login page
- `POST /login` - Process login
- `POST /logout` - Logout

### Books
- `GET /books` - List all books
- `GET /books/new` - Show create form
- `POST /books` - Create new book
- `GET /books/{id}/edit` - Show edit form
- `POST /books/{id}` - Update book
- `POST /books/{id}/delete` - Delete book

## Development

### Building the Project
```bash
./gradlew build
```

### Running Tests
```bash
./gradlew test
```

### Cleaning Build
```bash
./gradlew clean
```

## License

This is a demo application for educational purposes.
