# Bus Ticket Booking System

A desktop bus reservation project built with Java Swing and JDBC, using MySQL for database connectivity.

## Overview

The application demonstrates a multi-screen ticket-booking flow, including login, passenger details, seat selection, booking, cancellation, and ticket/payment-related screens.

## Tech stack

- Java (J2SE)
- Java Swing / AWT
- JDBC
- MySQL
- MySQL Connector/J

## Features represented in the source

- Desktop user-interface screens
- Passenger and journey detail entry
- Seat-selection workflow
- Database connection through JDBC
- Booking and cancellation screens

Some screens and flows may require further integration and testing before the application is considered production-ready.

## Prerequisites

- JDK installed
- MySQL Server
- A MySQL database named `bus_reservation`
- MySQL Connector/J added to the project classpath

## Database configuration

Configure these environment variables before running:

- `DB_URL` (optional; defaults to `jdbc:mysql://localhost:3306/bus_reservation?useSSL=false&serverTimezone=UTC`)
- `DB_USER`
- `DB_PASSWORD`

Never commit database passwords or other credentials.

## Compile and run

After placing the MySQL Connector/J JAR on the classpath, compile the Java files and launch the application:

```bash
javac -cp ".;mysql-connector-j.jar" *.java
java -cp ".;mysql-connector-j.jar" Main
```

On macOS/Linux, replace the classpath separator `; ` with `:` (without the space).

## Suggested next improvements

- Add a database schema and sample data script.
- Add validation and clear error handling for database failures.
- Remove generated `.class` files and duplicate build artifacts from version control.
- Add screenshots and a tested setup walkthrough.
- Add tests for booking, cancellation, and seat availability.

## Author

**Anju Charan** · [@charanft18](https://github.com/charanft18)