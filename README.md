# Java OOP Practice - Rental System

A comprehensive Java application demonstrating Object-Oriented Programming (POO) principles including inheritance, interfaces, abstraction, polymorphism, error handling, and logging.

## Project Overview

This project implements a rental management system where different types of items (vehicles, properties, electronics, etc.) can be rented out by various types of providers (individuals, businesses, associations).

## OOP Concepts Demonstrated

### 1. Interfaces
- **`Locationnable`**: Interface defining the contract for all rentable items
  - Common methods: `getId()`, `getName()`, `getDailyPrice()`, `isAvailable()`, `calculateRentalCost()`

### 2. Abstract Classes
- **`AbstractLocationnable`**: Base implementation for rentable items
- **`Locationneur`**: Abstract class for rental providers with abstract methods like `getType()` and `getTaxRate()`

### 3. Inheritance
**Locationnable entities:**
- `Voiture` (Car)
- `Maison` (House)
- `Argent` (Money/Loan)
- `PC` (Computer)
- `Velo` (Bicycle)

**Locationneur types:**
- `Personnel` (Individual) - 15% tax rate
- `Entreprise` (Business) - 25% tax rate
- `Association` (Non-profit) - 5-10% tax rate

### 4. Polymorphism
- Different items implementing the same `Locationnable` interface
- Different locationneur types with varying tax rates
- Collections of heterogeneous objects treated uniformly

### 5. Error Handling
Custom exceptions:
- `RentalException` (base exception)
- `ItemNotFoundException`
- `ItemNotAvailableException`
- `InvalidRentalPeriodException`

### 6. Logging
- SLF4J API with Logback implementation
- Console and file logging
- Different log levels (DEBUG, INFO, ERROR)
- Configuration in `logback.xml`

## Architecture

The project follows a layered architecture:

```
┌─────────────────┐
│   Controller    │  ← Entry point for user interactions
├─────────────────┤
│    Service      │  ← Business operations & orchestration
├─────────────────┤
│    Manager      │  ← Business logic & data management
├─────────────────┤
│    Entity       │  ← Domain models
└─────────────────┘
```

### Layers

1. **Entity Layer** (`com.tokiniaina.entity`)
   - Domain models (Voiture, Maison, PC, etc.)
   - Interfaces and abstract classes

2. **Manager Layer** (`com.tokiniaina.manager`)
   - `RentalManager`: Core business logic
   - Item and locationneur registration
   - Rental operations

3. **Service Layer** (`com.tokiniaina.service`)
   - `RentalService`: High-level business operations
   - Transaction management
   - Statistics and reporting

4. **Controller Layer** (`com.tokiniaina.controller`)
   - `RentalController`: Entry point for operations
   - User interaction handling

## Project Structure

```
src/
├── main/
│   ├── java/com/tokiniaina/
│   │   ├── controller/
│   │   │   └── RentalController.java
│   │   ├── entity/
│   │   │   ├── Locationnable.java (interface)
│   │   │   ├── AbstractLocationnable.java
│   │   │   ├── Locationneur.java (abstract)
│   │   │   ├── Voiture.java
│   │   │   ├── Maison.java
│   │   │   ├── PC.java
│   │   │   ├── Velo.java
│   │   │   ├── Argent.java
│   │   │   ├── Personnel.java
│   │   │   ├── Entreprise.java
│   │   │   └── Association.java
│   │   ├── exception/
│   │   │   ├── RentalException.java
│   │   │   ├── ItemNotFoundException.java
│   │   │   ├── ItemNotAvailableException.java
│   │   │   └── InvalidRentalPeriodException.java
│   │   ├── manager/
│   │   │   └── RentalManager.java
│   │   ├── service/
│   │   │   └── RentalService.java
│   │   └── Main.java
│   └── resources/
│       └── logback.xml
└── test/
    └── java/
```

## Technologies Used

- **Java 17**
- **Maven** - Build tool
- **SLF4J** - Logging facade
- **Logback** - Logging implementation
- **JUnit 5** - Testing framework
- **Checkstyle** - Code quality/linting
- **GitHub Actions** - CI/CD

## Building and Running

### Prerequisites
- JDK 17 or higher
- Maven 3.6+

### Build the project
```bash
mvn clean compile
```

### Run the application
```bash
mvn exec:java -Dexec.mainClass="com.tokiniaina.Main"
```

### Run tests
```bash
mvn test
```

### Run checkstyle
```bash
mvn checkstyle:check
```

### Package the application
```bash
mvn package
```

## CI/CD

The project includes a GitHub Actions workflow (`.github/workflows/ci.yml`) that automatically:
- Builds the project
- Runs tests
- Performs checkstyle validation
- Packages the application

## Features Demonstrated

1. **Item Registration**: Register different types of rentable items
2. **Locationneur Registration**: Register different types of rental providers
3. **Browse Items**: View available items by category
4. **Rental Transactions**: Rent items with automatic cost calculation including tax
5. **Return Items**: Process item returns
6. **Statistics**: View system statistics
7. **Error Handling**: Graceful handling of invalid operations
8. **Logging**: Comprehensive logging of all operations

## Example Usage

The `Main.java` class provides a comprehensive demonstration:

```java
// Create a rental provider
Personnel john = new Personnel("P001", "John", "Doe", ...);

// Create a rentable item
Voiture car = new Voiture("V001", "Tesla Model 3", new BigDecimal("120.00"), ...);

// Register both
controller.registerLocationneur(john);
controller.registerItem(car, john);

// Rent the item
BigDecimal cost = controller.rentItem("V001", startDate, endDate);

// Return the item
controller.returnItem("V001");
```

## Learning Objectives

This project demonstrates:
- Clean code principles
- SOLID principles
- Design patterns (layered architecture)
- Exception handling best practices
- Logging best practices
- Maven project structure
- CI/CD setup with GitHub Actions

## Author

Created as a practice project for learning Java OOP concepts.
