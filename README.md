# Hotel Management System (using java and jdbc)

## Description
This is a console-based Hotel Management System developed using Java and JDBC.
It uses while(true) loop and switch case for menu-driven operations.

## Features
- Auto-increment Reservation ID
- Current check-in time using timestamp
- Allocate and deallocate rooms
- View allocated rooms
- Fetch room number using reservation ID

## Database
Database Name: hotel_db  
Table Name: hotel  

Fields:
- r_id (INT, AUTO_INCREMENT, PRIMARY KEY)
- g_name (VARCHAR)
- cont_no (VARCHAR)
- address (VARCHAR)
- room_no (INT, UNIQUE)
- checkin_time (TIMESTAMP)

## Technologies Used
- Java
- JDBC
- MySQL
- GitHub

## ResultSet
ResultSet is used to fetch and display records from the database such as
guest details, room numbers, and check-in time.
