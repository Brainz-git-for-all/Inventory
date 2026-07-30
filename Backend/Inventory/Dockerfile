# Step 1: Use a lightweight JDK 21 image
FROM eclipse-temurin:21-jdk-alpine

# Step 2: Set the working directory inside the container
WORKDIR /app

# Step 3: Copy the compiled .jar file from your 'target' folder to the container
# Note: Run 'mvn clean package' first to create this file!
COPY target/*.jar app.jar

# Step 4: Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]