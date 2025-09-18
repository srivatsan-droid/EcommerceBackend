# ---- Build Stage ----
FROM eclipse-temurin:21-jdk as builder
WORKDIR /build
COPY . .
RUN ./mvnw clean package -DskipTests

# ---- Runtime Stage ----
FROM eclipse-temurin:21-jre
WORKDIR /app

# Copy built jar
COPY --from=builder /build/target/sriCart-0.0.1-SNAPSHOT.jar app.jar

# Copy production config
COPY src/main/resources/application-prod.properties /app/config/application-prod.properties

# (Optional) copy .env if you have it
# COPY .env /app

# Set environment variables
ENV SPRING_CONFIG_LOCATION=/app/config/
ENV SPRING_PROFILES_ACTIVE=prod

# Run app
ENTRYPOINT ["java", "-jar", "app.jar"]
