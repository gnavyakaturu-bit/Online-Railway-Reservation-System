# Online Reservation System

Java Swing railway reservation demo using SQLite and JDBC.

## Features
- Login and user registration
- Ticket booking form and unique demo PNR
- Fetch booking details by PNR
- Cancel a booking
- SQLite database created automatically

## Requirements
- JDK 17 or later
- Maven 3.8 or later
- Internet on first run to download SQLite JDBC

## Run
Open this folder in VS Code, open Terminal, then run:

```bash
mvn clean compile
mvn exec:java
```

Demo login:
- Username: `admin`
- Password: `admin123`

You may register another user in the login window. Password must have at least 8 characters and one number.

The app creates `reservation.db` in the project folder with `users` and `reservations` tables.

## Notes
This is an educational simulation, not a real railway booking system. It does not check live trains, seat availability, official PNRs, or payments. SHA-256 is used only as a basic demonstration; production apps should use Argon2id, bcrypt, or scrypt with unique salts. SQL operations use PreparedStatement.
