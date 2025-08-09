# Use a base image with Java and Maven
FROM openjdk:11-jdk-slim

# Set the working directory
WORKDIR /app

# Copy the Maven project files
COPY . .

# Build the Maven project
RUN mvn clean install

# Expose the port your application will run on
EXPOSE 8080

# Set the command to run your application
CMD ["java", "-jar", "target/*.jar"]
