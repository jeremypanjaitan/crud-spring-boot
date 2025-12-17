# Docker Deployment Guide

## Quick Start

### Using Docker Compose (Recommended)

```bash
# Build and start the application
docker-compose up --build

# Run in background (detached mode)
docker-compose up -d

# View logs
docker-compose logs -f

# Stop the application
docker-compose down
```

### Using Docker CLI

```bash
# Build the image
docker build -t book-management-app .

# Run the container
docker run -p 8080:8080 --name book-app book-management-app

# Run in background
docker run -d -p 8080:8080 --name book-app book-management-app

# View logs
docker logs -f book-app

# Stop the container
docker stop book-app

# Remove the container
docker rm book-app
```

## Access the Application

Once the container is running, open your browser:
- **URL**: http://localhost:8080
- **Login**: admin / admin or user / user

## Docker Files Explained

### Dockerfile
- **Multi-stage build** for smaller image size
- **Stage 1**: Builds the application using Gradle
- **Stage 2**: Creates runtime image with only the JAR file
- **Base Image**: Eclipse Temurin JRE 17 Alpine (~200MB final size)

### docker-compose.yml
- Simplifies container orchestration
- Includes health checks
- Auto-restart policy
- Port mapping configuration

### .dockerignore
- Excludes unnecessary files from Docker build
- Reduces build context size
- Speeds up build process

## Useful Docker Commands

```bash
# View running containers
docker ps

# View all containers (including stopped)
docker ps -a

# View images
docker images

# Remove image
docker rmi book-management-app

# Access container shell
docker exec -it book-app sh

# Check container resource usage
docker stats book-app

# Rebuild without cache
docker build --no-cache -t book-management-app .

# Clean up unused Docker resources
docker system prune -a
```

## Troubleshooting

### Port Already in Use
```bash
# Find process using port 8080
lsof -ti:8080

# Kill the process
lsof -ti:8080 | xargs kill -9
```

### Container Won't Start
```bash
# Check container logs
docker logs book-app

# Check with verbose output
docker logs --tail 100 book-app
```

### Out of Memory
Edit `docker-compose.yml` and adjust memory limits:
```yaml
environment:
  - JAVA_OPTS=-Xmx1024m -Xms512m
```

## Production Considerations

### Environment Variables
You can override default settings:

```bash
docker run -p 8080:8080 \
  -e JAVA_OPTS="-Xmx1024m -Xms512m" \
  book-management-app
```

### Persistence (Optional)
To persist H2 database data (change from in-memory to file-based):

1. Update `application.properties`:
```properties
spring.datasource.url=jdbc:h2:file:/data/bookdb
```

2. Add volume in `docker-compose.yml`:
```yaml
volumes:
  - ./data:/data
```

### Health Check
The application includes a health check endpoint:
- Checks `/login` endpoint every 30 seconds
- Starts after 40 seconds
- Retries 3 times before marking unhealthy

```bash
# Check health status
docker inspect --format='{{json .State.Health}}' book-app | jq
```

## CI/CD Pipeline Example

### GitHub Actions
```yaml
- name: Build Docker image
  run: docker build -t book-management-app .

- name: Run tests in container
  run: docker run book-management-app ./gradlew test

- name: Push to registry
  run: |
    docker tag book-management-app registry/book-management-app:latest
    docker push registry/book-management-app:latest
```

## Security Best Practices

1. **Don't expose H2 console in production**
   - Set `spring.h2.console.enabled=false`

2. **Use environment variables for secrets**
   - Never hardcode passwords in Dockerfile

3. **Run as non-root user** (future improvement):
```dockerfile
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring
```

4. **Keep base images updated**
   - Regularly update to latest Eclipse Temurin versions

## Additional Resources

- [Docker Documentation](https://docs.docker.com/)
- [Docker Compose Documentation](https://docs.docker.com/compose/)
- [Spring Boot Docker Guide](https://spring.io/guides/topicals/spring-boot-docker/)
