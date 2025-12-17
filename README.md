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

**Option 1: Local Development**
- Java 17 or higher
- Gradle (included via wrapper)

**Option 2: Docker**
- Docker
- Docker Compose (optional, but recommended)

### Running the Application

#### Option 1: Local Development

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

#### Option 2: Using Docker

**Using Docker Compose (Recommended):**

1. **Build and run:**
   ```bash
   docker-compose up --build
   ```

2. **Run in detached mode:**
   ```bash
   docker-compose up -d
   ```

3. **Stop the application:**
   ```bash
   docker-compose down
   ```

**Using Docker directly:**

1. **Build the Docker image:**
   ```bash
   docker build -t book-management-app .
   ```

2. **Run the container:**
   ```bash
   docker run -p 8080:8080 --name book-app book-management-app
   ```

3. **Stop and remove the container:**
   ```bash
   docker stop book-app
   docker rm book-app
   ```

4. **Access the application:**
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

## Docker

### Dockerfile Structure

The Dockerfile uses a **multi-stage build** approach for optimization:

**Stage 1: Build**
- Uses `gradle:8.5-jdk17` image
- Copies source code and dependencies
- Builds the application JAR file
- Excludes tests to speed up the build

**Stage 2: Runtime**
- Uses lightweight `eclipse-temurin:17-jre-alpine` image (smaller footprint)
- Copies only the built JAR from the build stage
- Exposes port 8080
- Sets JVM options for containerized environments
- Final image size: ~200MB (vs ~800MB without multi-stage)

### Docker Compose

The `docker-compose.yml` includes:
- Automatic build and run configuration
- Port mapping (8080:8080)
- Health checks
- Auto-restart policy
- Environment variable configuration

### Docker Commands Cheat Sheet

```bash
# Build and run with Docker Compose
docker-compose up --build

# View logs
docker-compose logs -f

# Stop and remove containers
docker-compose down

# Rebuild image
docker-compose build --no-cache

# Check container status
docker ps

# Access container shell
docker exec -it book-management-crud sh
```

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
