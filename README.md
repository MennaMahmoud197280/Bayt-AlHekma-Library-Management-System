# Bayt Al Hekma Library Management System

## Project Overview
Bayt Al Hekma Library Management System is a Java console application developed using Object-Oriented Programming (OOP) principles.

The system helps library staff manage books, magazines, DVDs, and registered members (students and teachers). It supports adding items, registering members, borrowing and returning items, displaying records, and calculating late return fees.

## Features
- Add Books, Magazines, and DVDs.
- Register Students and Teachers.
- Display all library items and registered members.
- Borrow and return library items.
- Prevent borrowing an already borrowed item.
- Enforce borrowing limits:
  - Students: Maximum 3 items.
  - Teachers: Maximum 5 items.
- Calculate late return fees automatically.
- Validate user input and prevent duplicate IDs.
- Keep item availability and member borrowing counts consistent.

## Technologies Used
- Java 17+
- Object-Oriented Programming (OOP)
- Arrays for data storage
- Java Scanner for user input

## Project Structure

- `Main`: Application entry point and console menu.
- `Library`: Manages library items, members, and borrowing/returning rules.
- `LibraryItem`: Abstract parent class for library items.
- `Book`: Represents a book.
- `Magazine`: Represents a magazine.
- `DVD`: Represents a DVD.
- `Member`: Abstract parent class for library members.
- `Student`: Represents a student member.
- `Teacher`: Represents a teacher member.

## Late Fees

| Item Type | Late Fee Per Day |
|---|---:|
| Book | EGP 0.50 |
| Magazine | EGP 0.25 |
| DVD | EGP 1.00 |

The late fee is calculated based on the number of late days multiplied by the item's daily fee.

## How to Run

1. Clone or download the repository.
2. Open the project in IntelliJ IDEA or another Java IDE.
3. Make sure Java 17 or later is installed.
4. Run the `Main.java` file.

Alternatively, compile and run from the directory containing the Java source files:

```bash
javac *.java
java Main
```

## Data Storage
The application uses arrays to store library items and members in memory. Each array has a maximum capacity of 10 objects.

Data is not saved after the application is closed.

## Testing
The project includes a `TESTS.md` file documenting the required test cases, expected results, and actual results.

## Author
Menna Mahmoud
