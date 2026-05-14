# Parking Lot - Low Level Design

A clean, interview-oriented Parking Lot Management System implemented in Java. Demonstrates core OOP principles, SOLID design, Strategy Pattern, and Factory Pattern.

## Project Structure

```
parking-lot/
│
├── build.gradle                # Gradle build config (Java 21, application plugin)
├── settings.gradle             # Project name
├── gradlew / gradlew.bat       # Gradle wrapper (no local Gradle install needed)
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── parkinglot/
│                   ├── Main.java                           # Driver program
│                   │
│                   ├── entity/                             # Domain models
│                   │   ├── Vehicle.java
│                   │   ├── ParkingSpot.java
│                   │   └── Ticket.java
│                   │
│                   ├── enums/                              # Enumerations
│                   │   └── VehicleType.java
│                   │
│                   ├── strategy/                           # Spot selection strategies
│                   │   ├── ParkingSpotLookupStrategy.java  # Interface
│                   │   └── FirstAvailableLookupStrategy.java
│                   │
│                   ├── manager/                            # Spot managers per vehicle type
│                   │   ├── ParkingSpotManager.java         # Base class
│                   │   ├── TwoWheelerManager.java
│                   │   └── FourWheelerManager.java
│                   │
│                   ├── factory/                            # Factory for manager resolution
│                   │   └── ParkingSpotManagerFactory.java
│                   │
│                   └── service/                            # Business logic / orchestration
│                       └── EntranceGate.java
│
└── ProblemStatement.txt        # Original problem statement
```

## Design Patterns Used

| Pattern | Where | Why |
|---------|-------|-----|
| **Strategy** | `ParkingSpotLookupStrategy` | Swappable spot selection algorithms |
| **Factory** | `ParkingSpotManagerFactory` | Resolves correct manager based on vehicle type |
| **Template Method** | `ParkingSpotManager` base class | Common allocate/release logic, subclasses for type specificity |

## How to Run

```bash
# Run the application
./gradlew run

# Build only (compile + package)
./gradlew build

# Clean build artifacts
./gradlew clean
```

**Expected Output:**

```
Bike Parked!
Spot: B1

Car Parked!
Spot: C1
```

## Prerequisites

- **Java 21** (the Gradle toolchain will auto-download it if not present)
- No other dependencies required

## IDE Setup (IntelliJ IDEA)

1. Open IntelliJ IDEA
2. **File → Open** → Select the `ParkingLot/` directory
3. IntelliJ will auto-detect the Gradle project and import it
4. Wait for indexing to complete
5. Run `Main.java` directly or use the Gradle tool window

## Extending the System

- **New vehicle type**: Add to `VehicleType` enum, create a new manager in `manager/`, register it in the factory
- **New spot selection strategy**: Implement `ParkingSpotLookupStrategy` interface
- **Exit gate / payment**: Add to `service/` package
- **Exceptions**: Create `exceptions/` package when needed
