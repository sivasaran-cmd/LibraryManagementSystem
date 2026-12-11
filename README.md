# Library Management System (Java)

A menu-driven console application built with **Core Java and OOP principles**
to manage book inventory, member records, and issue/return transactions.
Data is persisted using plain **file handling** (`BufferedReader` /
`BufferedWriter`) — no database or JDBC required, so it runs standalone.

## Project Structure

```
LibraryManagementSystem/
├── src/
│   ├── Book.java                     # Book model (id, title, author, issue status)
│   ├── Member.java                   # Member model (id, name, email)
│   ├── Library.java                  # Core logic + file persistence
│   └── LibraryManagementSystem.java  # Main class / console menu
└── data/                             # Auto-created at runtime to store .txt data files
```

## How to Compile & Run

You need a JDK installed (Java 8+).

```bash
cd src
javac *.java
java LibraryManagementSystem
```

A `data/` folder will be created automatically in the directory you run the
program from (`books.txt`, `members.txt`, `transactions.txt`) to persist
your data between runs.

## Features

1. **Add Book** — register a new book with ID, title, and author.
2. **View All Books** — list every book with its availability status.
3. **Register Member** — add a new library member.
4. **View All Members** — list all registered members.
5. **Issue Book** — issue an available book to a registered member.
6. **Return Book** — mark an issued book as returned.
7. **Search Book** — search books by title or author keyword.
8. **Exit**

Every issue/return action is also appended to `data/transactions.txt` as a
simple audit log (type, book ID, member ID, timestamp).

## Sample Run

```
=== Library Management System ===

1. Add Book
2. View All Books
3. Register Member
4. View All Members
5. Issue Book
6. Return Book
7. Search Book
0. Exit
Choose an option: 1
Book ID: B001
Title: The Alchemist
Author: Paulo Coelho
Book added successfully.
```

## Contributing

Contributions are welcome — see [CONTRIBUTING.md](CONTRIBUTING.md).

## License

This project is open source under the [MIT License](LICENSE).
