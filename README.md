# UCU Library Management System

A console-based Java library management system demonstrating object-oriented programming concepts including inheritance, abstraction, encapsulation, polymorphism, aggregation, association, validation, and exception handling.

The project is currently not persisted to a database or file. Library items and members are held in memory while the application is running.

## Features

- Register library items and members.
- Manage books, magazines, and DVDs through a common `LibraryItem` base class.
- Borrow and return items.
- Enforce a three-item borrowing limit per member.
- Prevent borrowing while a member has an unpaid fine.
- Calculate item-specific late fees.
- Allow members to make partial or complete fine payments.
- Reject invalid, duplicate, unknown, and inconsistent operations.
- Run a guided interactive menu or a predefined demonstration.
- Run a built-in test suite without external test frameworks.

## Project structure

| File | Purpose |
| --- | --- |
| `Main.java` | Demonstrates polymorphism, borrowing, returns, fines, and data-integrity checks. |
| `Menu.java` | Interactive console interface for managing library data. |
| `Library.java` | Coordinates items and members and enforces library operations. |
| `LibraryItem.java` | Abstract parent class for all lendable items. |
| `Book.java` | 14-day loan; 500 UGX per late day. |
| `Magazine.java` | 7-day loan; 300 UGX per late day. |
| `DVD.java` | 3-day loan; 1000 UGX per late day. |
| `Member.java` | Stores a member's loans and outstanding fines. |
| `Tests.java` | Hand-written automated test suite. |
| `PROJECT_DOCUMENTATION.pdf` | Additional project documentation. |

## Requirements

- Java Development Kit (JDK) 8 or newer
- A terminal or command prompt

Check that Java is installed:

```bash
java -version
javac -version
```

## Compile

From the project directory, compile all Java source files:

```bash
javac *.java
```

This creates `.class` files alongside the source files.

## Run the interactive menu

```bash
java Menu
```

The menu starts with sample books, a magazine, a DVD, and two members.

```text
===== UCU Library =====
1. List all items
2. Add an item (book / magazine / DVD)
3. Add a member
4. Borrow an item
5. Return an item
6. Pay a fine
7. Show a member
0. Exit
```

Menu operations use member and item IDs. Example IDs include `S001`, `S002`, `B001`, `B002`, `M001`, and `D001`.

## Run the demonstration

```bash
java Main
```

The demonstration prints examples of:

- Polymorphic item descriptions.
- Normal borrowing and returning.
- On-time and late returns.
- Overdue fine calculation.
- Rejected invalid operations.
- Partial fine payment and borrowing again.

## Run the tests

```bash
java Tests
```

You can also compile and run the test suite in one sequence:

```bash
javac *.java && java Tests
```

The suite prints each pass or failure and exits with status code `1` if any test fails.

## Rules and validation

- Item IDs, titles, member IDs, and names cannot be empty.
- Book authors cannot be empty.
- Magazine issue numbers must be positive.
- DVD durations must be positive.
- Item and member IDs must be unique.
- A member may hold at most 3 items.
- A member cannot borrow while outstanding fines are above zero.
- An item cannot be borrowed by a second member until it is returned.
- A fine payment must be positive and cannot exceed the amount owed.
- Negative return-day values are rejected.
- Invalid operations throw `IllegalArgumentException` or `IllegalStateException`.

## Late fees

Late fees are calculated per item type:

| Type | Loan period | Fee per late day |
| --- | ---: | ---: |
| Book | 14 days | 500 UGX |
| Magazine | 7 days | 300 UGX |
| DVD | 3 days | 1000 UGX |

For example, a DVD returned after 6 days is 3 days late, producing a fine of `3 x 1000 = 3000 UGX`.

## OOP concepts

- **Inheritance:** `Book`, `Magazine`, and `DVD` extend `LibraryItem`.
- **Abstraction:** `LibraryItem` requires subclasses to provide type, loan period, late fee, and description behavior.
- **Encapsulation:** fields are private or package-private and accessed through controlled methods.
- **Polymorphism:** the library stores and processes items through `LibraryItem` references.
- **Aggregation:** the library owns collections of item and member objects.
- **Association:** a member can borrow up to three library items.
- **Validation:** constructors and service methods reject invalid state and input.

## Current limitations

- Data is not saved after the application exits.
- No graphical user interface is included.
- The project is a console application.
- The PDF documentation is informational and is not required to compile or run the code.
