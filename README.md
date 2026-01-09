README – TRAIN BOOKING SYSTEM

Project Name: Train Booking System
Type: Console-based Java Application

Technologies Used:
Java
Object-Oriented Programming (OOP)
Jackson Library (JSON handling)
BCrypt (Password hashing)
File Handling

Project Features:

1. User Signup
User can create an account by entering a username and password.
The password is hashed and stored securely in users.json file.

2. User Login
User logs in using username and password.
Credentials are validated against hashed passwords stored in users.json.
Only logged-in users can book or cancel tickets.

3. Search Trains
User enters source and destination.
The system searches trains.json and displays matching trains along with station timings.

4. Seat Availability
Each train has a seat layout represented as a 2D matrix.
0 means seat is available.
1 means seat is already booked.

Example:
0 0 1 0
1 0 0 0
0 1 0 1

5. Book a Seat
User selects a train.
Seat matrix is displayed.
User enters how many seats they want to book.
User provides row and column indexes for each seat.
The system checks if all selected seats are available.
If yes, seats are marked as booked and saved to trains.json.
A ticket is generated with a unique ticket ID.
The ticket is added to the user’s booking list in users.json.

6. Fetch Bookings
User can view all tickets booked by them.
Ticket details include ticket ID, train ID, seat numbers, and booking time.

7. Cancel Booking
User enters ticket ID to cancel.
The system finds the ticket.
Booked seats are freed (1 changed back to 0).
Ticket is removed from the user’s booking list.
Updated data is saved back to users.json and trains.json.

Data Storage:

users.json
Stores user details such as username, hashed password, and list of booked tickets.

trains.json
Stores train details including train ID, station timings, and seat matrix.

Concepts Covered:

Object-Oriented Programming
Service layer design
Password hashing and authentication
File-based persistence
Seat allocation using matrix
Atomic booking logic
Exception handling
Java Streams and Optional

Project Summary:

This is a console-based Java Train Booking System that supports user authentication, train search, seat booking using matrix logic, ticket generation, booking cancellation, and JSON-based data persistence without using a database.
