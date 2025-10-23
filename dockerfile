# -------------------- STAGE 1: BUILD THE APPLICATION --------------------
# Use an official Maven image as the build environment base
FROM maven:3.9.6-eclipse-temurin-21 AS build

# Set the working directory
WORKDIR /app

# Copy the pom.xml and the project files to the container
COPY pom.xml .
COPY src ./src

# Build the application - the JAR file will be in target/
# This is where the actual compilation and packaging happens
RUN mvn clean package -DskipTests

# -------------------- STAGE 2: CREATE THE FINAL IMAGE --------------------
# Use a lighter JRE-only base image for the runtime environment
FROM eclipse-temurin:21-jre-alpine

# Set the working directory
WORKDIR /app

# Copy the built JAR file from the 'build' stage into the new image
# Replace 'your-app-name-0.0.1-SNAPSHOT.jar' with your actual JAR file name
# You can find the exact name in your target directory
ARG JAR_FILE=target/user_greeting_app-0.0.1-SNAPSHOT.jar
COPY --from=build /app/${JAR_FILE} app.jar

# Expose the default Spring Boot port
EXPOSE 9090

# Command to run the application when the container starts
ENTRYPOINT ["java", "-jar", "app.jar"]