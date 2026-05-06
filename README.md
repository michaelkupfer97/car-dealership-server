# car-dealership-server

A Java TCP server for managing car dealership inventory, customers, and sales — built with a clean layered architecture and a generic in-memory repository.

## Overview

This project simulates a car dealership backend accessible over a TCP socket. A client connects to the server and sends text-based commands (e.g. `ADD_CAR`, `RESERVE`, `SELL`) to manage cars, customers, and deals in real time.

## Project Structure

```
car-dealership-server/
├── src/
│   └── dealership/
│       ├── Main.java                        # Local demo (no server)
│       ├── domain/
│       │   ├── Car.java                     # Car entity with state machine
│       │   ├── Customer.java                # Customer entity
│       │   ├── Deal.java                    # Deal entity (auto UUID + timestamp)
│       │   └── VehicleStatus.java           # Enum: AVAILABLE → RESERVED → SOLD
│       ├── exceptions/
│       │   ├── EntityNotFoundException.java
│       │   ├── DuplicateEntityException.java
│       │   ├── CarNotFoundException.java
│       │   ├── CustomerNotFoundException.java
│       │   ├── DealNotFoundException.java
│       │   ├── DuplicateCarException.java
│       │   ├── DuplicateCustomerException.java
│       │   ├── DuplicateDealException.java
│       │   └── InvalidCarStateException.java
│       ├── repository/
│       │   ├── Repository.java              # Generic repository interface
│       │   ├── InMemoryRepository.java      # Generic in-memory implementation
│       │   ├── CarRepository.java
│       │   ├── CustomerRepository.java
│       │   └── DealRepository.java
│       ├── service/
│       │   ├── InventoryService.java        # Reserve / sell car logic
│       │   └── SalesService.java            # Validate and create deals
│       └── net/
│           ├── DealershipServer.java        # TCP server (port 5555)
│           └── DealershipClient.java        # TCP client (interactive CLI)
```

## Architecture

The project follows a clean **layered architecture**:

- **Domain** — pure Java entities with no dependencies
- **Repository** — `InMemoryRepository<T, ID>` is a single generic class that handles all CRUD logic using constructor-injected function references (`idExtractor`, `notFoundFactory`, `duplicateFactory`). Each specific repository (`CarRepository`, etc.) wraps it with typed methods.
- **Service** — business logic layer (`InventoryService`, `SalesService`) that coordinates between repositories
- **Net** — TCP server/client using `ServerSocket` / `Socket`

### Car State Machine

```
AVAILABLE → RESERVED → SOLD
```

A car must be reserved before it can be sold. Any invalid transition throws `InvalidCarStateException`.

## How to Run

### Option 1 — Local demo (no server)
Run `Main.java` directly in IntelliJ.

### Option 2 — TCP Server + Client

**Start the server:**
```
Run DealershipServer.java
```

**Start the client:**
```
Run DealershipClient.java
```

## Supported Commands

| Command | Format | Example |
|---|---|---|
| Ping | `PING` | `PING` |
| Add car | `ADD_CAR\|id\|manufacturer\|model\|year` | `ADD_CAR\|CAR-1\|Ford\|Mustang\|2025` |
| List cars | `LIST_CARS` | `LIST_CARS` |
| Reserve car | `RESERVE\|carId` | `RESERVE\|CAR-1` |
| Add customer | `ADD_CUSTOMER\|id\|name\|phone` | `ADD_CUSTOMER\|CUST-1\|Dana\|050-1234567` |
| Sell car | `SELL\|carId\|customerId` | `SELL\|CAR-1\|CUST-1` |

## Technologies

- Java 11+
- `java.net.ServerSocket` / `Socket` — TCP communication
- Generic types & functional interfaces (`Function<T, R>`) — for the repository pattern
- `UUID` — auto-generated deal IDs
- `LocalDateTime` — deal timestamps