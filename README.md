# Car Dealership Management System

A Java application developed as part of the **Programming II** course (Informatics Engineering – IPVC, 2022/2023), designed to manage the daily operations of a car dealership.

The system provides different levels of access depending on the user's role, allowing administrators and dealership managers to manage vehicles, reservations, sales, and users, while customers can browse, reserve, and purchase vehicles.

## Features

The application supports three types of users, each with different permissions:

### Administrator (ADMIN)
- Add, list, edit, deactivate, and delete vehicles.
- View and validate reservations.
- View completed sales.
- List, edit, and delete users.
- Manage user permissions.

### Dealership Manager (USER_MANAGER)
- Add, list, and deactivate vehicles.
- View and validate reservations.
- View sales.
- List registered users.

### Customer (USER)
- Browse available (active) vehicles.
- Reserve vehicles.
- Purchase vehicles after their reservations have been validated.

## Technologies

- **Java** – Application development.
- **Object-Oriented Programming (OOP)** – Application structure and business logic.

## Screenshots

### Main Menu
![Main Menu](screenshots/main-menu.png)

### Administrator Menu
![Administrator Menu](screenshots/admin-menu.png)

### Reservations
![Reservations](screenshots/reservations.png)

### Customer Menu
![Customer Menu](screenshots/user-menu.png)

### Vehicle Management
![Vehicle Management](screenshots/vehicle-management.png)

### Vehicle Reservation
![Vehicle Management](screenshots/vehicle-reservation.png)

## Application Overview

The application follows a menu-based interface, allowing users to navigate through the available operations according to their assigned role.

Users can register and log in, while the administrator account is automatically available in the system.

The reservation process requires validation by an administrator or dealership manager before a customer can proceed with the purchase.

## Academic Context

Developed for the **Programming II** course at the School of Technology and Management, Polytechnic Institute of Viana do Castelo (IPVC), during the 2022/2023 academic year.
