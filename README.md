# Expense Tracker CLI (Java)

A modular, test-driven command-line expense tracker built in Java 25 and Maven. Designed around strict layer separation, immutable value types, and automated unit testing.

## Features

- **Expense Management:** Create, list, and delete expenses with auto-incrementing IDs and fail-fast domain validation.
- **Category Filtering:** Filter expenses across predefined categories (`FOOD`, `TRANSPORT`, `UTILITIES`, `ENTERTAINMENT`, `OTHERS`) using Java Streams.
- **Monthly Analytics:** Query itemized expenses and exact `BigDecimal` spending totals for any given year and month.
- **Resilient CLI:** Line-buffered `Scanner` input parsing with boundary exception handling (`DateTimeParseException`, `ExpenseNotFoundException`, `IllegalArgumentException`) so malformed user input never terminates the session.

## Architecture

The application follows a decoupled, three-layer architecture so business logic remains independent of console I/O and ready for database persistence:

```text
src/
├── main/java/com/sayooj/expensetracker/
│   ├── Main.java                       # Composition root (wires dependencies)
│   ├── model/
│   │   ├── Category.java               # Expense category enum
│   │   └── Expense.java                # Domain entity with invariant checks
│   ├── exception/
│   │   └── ExpenseNotFoundException.java
│   ├── service/
│   │   └── ExpenseService.java         # Business logic & Stream aggregations
│   └── ui/
│       └── ConsoleUI.java              # Thin CLI adapter & input validation
└── test/java/com/sayooj/expensetracker/
    └── service/
        └── ExpenseServiceTest.java     # JUnit 5 unit test suite