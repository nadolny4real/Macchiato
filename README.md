# Macchiato ☕ - Experimental Java Mini Bank

This project was created for educational purposes to practice Java, Object-Oriented Programming (OOP), and database integration.

It runs via a terminal interface and uses SQLite for data persistence. The core features of this mini banking system are:

- **Account Creation:** Register with a username and password and start with an initial balance.
- **Profile Updates:** Change your username or password without affecting your banking data (balance and transfer history).
- **Transfers:** Send money to other accounts and receive transfers from them.
- **Transaction History:** View a record of all sent and received transfers.

## Architecture & Main Classes

The project is organized around a few core classes:

- **`Main`:** Ties the application together by handling user input, navigating the terminal menu, and calling the appropriate methods to fulfill each request.
- **`Usuario`:** Encapsulates user data using getters and setters for almost all database fields. The sole exception is the password, which is never exposed directly; instead, it provides a comparison method that verifies whether a login attempt matches the stored password.
- **`ConnectionFactory`:** Defines the database path and creates the SQLite connection.
- **`Initializer`:** Sets up the database by running the SQL commands located in the `migration` folder.
