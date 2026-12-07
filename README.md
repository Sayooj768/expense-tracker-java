# Expense Tracker CLI (Java + PostgreSQL)

A modular, test-driven command-line expense tracker built in Java 25, Maven, and PostgreSQL. Designed around the **Repository Pattern**, strict layer separation, immutable value types, and automated unit testing.

## Features

- **Persistent Storage:** Stores expenses permanently in PostgreSQL via parameterized JDBC queries (`PreparedStatement` with `RETURNING *`), with an interchangeable in-memory repository for fast unit testing.
- **Expense Management:** Create, list, and delete expenses with database-generated `BIGSERIAL` IDs and fail-fast domain validation.
- **Category Filtering:** Filter expenses across predefined categories (`FOOD`, `TRANSPORT`, `UTILITIES`, `ENTERTAINMENT`, `OTHERS`) using Java Streams.
- **Monthly Analytics:** Query itemized expenses and exact `BigDecimal` spending totals for any given year and month.
- **Resilient CLI:** Line-buffered `Scanner` input parsing with boundary exception handling (`DateTimeParseException`, `ExpenseNotFoundException`, `IllegalArgumentException`) so malformed user input never terminates the session.

## Architecture

The application follows a decoupled, three-layer architecture where business logic depends only on the `ExpenseRepository` interface—allowing storage backends to swap without touching service or UI code:

```text
src/
├── main/
│   ├── java/com/sayooj/expensetracker/
│   │   ├── Main.java                                # Composition root (loads .env & wires dependencies)
│   │   ├── model/
│   │   │   ├── Category.java                        # Expense category enum
│   │   │   └── Expense.java                         # Domain entity with invariant checks
│   │   ├── exception/
│   │   │   └── ExpenseNotFoundException.java
│   │   ├── repository/
│   │   │   ├── ExpenseRepository.java               # Storage contract (interface)
│   │   │   ├── InMemoryExpenseRepository.java       # Map-backed implementation for fast unit tests
│   │   │   └── PostgresExpenseRepository.java       # JDBC + PostgreSQL implementation
│   │   ├── service/
│   │   │   └── ExpenseService.java                  # Business logic & Stream aggregations
│   │   └── ui/
│   │       └── ConsoleUI.java                       # Thin CLI adapter & input validation
│   └── resources/
│       └── schema.sql                               # PostgreSQL DDL schema
└── test/java/com/sayooj/expensetracker/
    └── service/
        └── ExpenseServiceTest.java                  # JUnit 5 unit test suite