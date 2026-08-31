# Use eclipse-temurin as the base image
FROM eclipse-temurin:21-jdk

# Set the working directory inside the container
WORKDIR /app

# Copy the source code into the container
COPY src /app/src
COPY pom.xml /app/

# Install Maven in the container
RUN apt-get update && apt-get install -y maven

# Run Maven to resolve dependencies
RUN mvn clean compile

# Expose the application port (optional)
EXPOSE 8080

# Command to run the application
CMD ["mvn", "exec:java"]
