# Pension Forecast Store

## Description
This project is a Spring Boot application built with Maven. It provides a mechanism to store and retrieve data for
pension forecasts, for use with the Angular Development project.

## Prerequisites
Ensure the following software is installed on your machine:
- Java Development Kit (JDK) 17 or higher
- Maven 3.8 or higher
- Git
- An IDE (e.g., IntelliJ IDEA)

## Installation

1. **Clone the Repository**:
   ```bash
   git clone https://github.com/vppmatt/pension-forecast-store.git
   cd pension-forecast-store
   ```

2. **Build the Project**:
   Run the following Maven command to download dependencies and build the project:
   ```bash
   mvn clean package
   ```

3. **Run the Application**:
   Start the Spring Boot application using:
   ```bash
   java -jar target/pension-forecast-store-0.0.1-SNAPSHOT.jar
   ```

4. **Access the Application**:
   Here is an example curl request to store data - you will get back a GUID for the request
   ```bash
   curl -X POST -d '{"data":{"currentAge":46,"retireTargetAge":67,"statePension":11973,"finalSalaryPension":23000,"definedContribPension":44000,"definedContribContribution":778}}' -H "Accept: application/json" -H "Content-Type: application/json" http://localhost:8080/api/forecast
   ```

    You can then retrieve the data with:

    ```bash
      curl http://localhost:8080/api/forecast/<reference>
   ```
   
5. **Note**: The data is stoerd in memory and will be lost if the application is restarted. The data provided can be any valid JSON.
