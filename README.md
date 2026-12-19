# Macchiato ☕ — Experimental Java Bank
 
![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Build-Maven-blue?logo=apachemaven&logoColor=white)
![SQLite](https://img.shields.io/badge/DB-SQLite-07405e?logo=sqlite&logoColor=white)
 
An educational project to practice **Java**, **object-oriented design**, and **database persistence** by simulating the core operations of a bank: accounts, transfers, and transaction history.
 
*Status: early-stage, actively evolving.*
 
## Features
 
- **Account creation** — register with a username and password, starting with an initial balance.
- **Profile updates** — change your username or password without affecting your balance or transfer history.
- **Transfers** — send and receive money between accounts.
- **Transaction history** — view everything you've sent and received.
 
## In progress
 
- [ ] GUI with JavaFX
- [ ] Loan and interest simulation
 
## Architecture
 
| Class | Package | Responsibility |
|---|---|---|
| `Main` | `com.macchiato` | Terminal menu: reads user input and drives the other classes. |
| `Usuario` | `com.macchiato` | User data via getters/setters. The password is never exposed directly — it's only compared through a dedicated method at login. |
| `ConnectionFactory` | `com.macchiato.repository` | Defines the database path and opens the SQLite connection. |
| `DatabaseInitializer` | `com.macchiato.repository` | Runs the SQL scripts in `db/migration/` to set up the schema on first run. |
 
## Stack
 
- Java 21
- Maven (`exec-maven-plugin`)
- SQLite (`sqlite-jdbc`)
 
## Running it
 
Requirements: JDK 21+ and Maven.
 
```bash
git clone https://github.com/nadolny4real/Macchiato.git
cd Macchiato
mvn compile exec:java
```
 
## Author
 
[João Vitor Nadolny](https://github.com/nadolny4real)
 
