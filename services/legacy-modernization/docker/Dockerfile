# ====================
# Legacy Banking Modernization Dockerfile
# ====================

FROM eclipse-temurin:17-jdk-focal AS build
WORKDIR /app

# Copy maven project files
COPY pom.xml .
COPY .mvn .mvn

# Download dependencies (cached layer)
RUN ./mvnw dependency:go-offline -q

# Copy source code
COPY src src

# Build the application
RUN ./mvnw package -DskipTests -q

# Runtime stage
FROM eclipse-temurin:17-jre-focal
WORKDIR /app

# Copy the jar from build stage
COPY --from=build /app/target/legacy-modernization-1.0.0-SNAPSHOT.jar app.jar

# Add entrypoint
ENTRYPOINT ["java", "-jar", "app.jar"]

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s \
  CMD curl -f http://localhost:8080/actuator/health || exit 1

# Expose port
EXPOSE 8080

# Set profile default
ENV SPRING_PROFILES_ACTIVE=local

# JVM arguments
JAVA_OPTS="-Xmx512m -Xms256m -XX:+ResizeStack -XX:MaxRAMPercentage=75.0"
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
