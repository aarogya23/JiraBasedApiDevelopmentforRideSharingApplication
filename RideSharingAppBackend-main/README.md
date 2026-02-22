# RideSharingAppBackend
Update on the backend of ride sharing application



🧠 Discount Logic

The system checks the current date using LocalDate.now()

If the current month is December and the day is 20 or later, the Christmas discount is activated

A 60% discount is applied to the original ride price

If the date is outside the Christmas period, the original price remains unchanged



⚙️ Technical Implementation

Controller: RideController

Endpoint: POST /api/rides/save

Discount Percentage: 60%

Trigger Condition: December 20 onwards

private static final double DISCOUNT_PERCENT = 60.0;

private boolean isChristmasPeriod() {
    LocalDate today = LocalDate.now();
    return today.getMonthValue() == 12 && today.getDayOfMonth() >= 20;
}


💰 Price Calculation Flow

Validate ride details (vehicle type, distance, price)

Store the original price

Check if the current date falls under the Christmas period

If valid:

Calculate discount amount

Deduct it from the original price

Save the ride details to the database

Return a detailed response including discount information


🏗️ Ride Sharing Application Architecture

This application follows a layered architecture to ensure scalability, security, and maintainability.

1. Client Layer

The Client Layer includes:

Mobile App (Android/iOS)

Web App

These clients act as the user interface where passengers and drivers interact with the system. All requests are sent securely to the backend through HTTP/HTTPS.

2. Backend Layer

The Backend Layer handles all business logic and communication:

API Gateway: Acts as a single entry point for all client requests.

Authentication Service: Manages user login, registration, and authorization.

User Service: Handles user profiles and account management.

Ride Service: Manages ride creation, matching, tracking, and status updates.

Payment Service: Processes payments and fare calculations.

Notification Service: Sends real-time notifications such as ride updates and payment confirmations.


3. Database Layer

Each core service communicates with its own database:

User DB: Stores user-related data.

Ride DB: Stores ride details and trip history.

Payment DB: Stores transaction and payment records.

This separation improves data security and system performance.

4. External Services

The system integrates with third-party services:

Maps/Geolocation API for route calculation and live tracking.

SMS/Email Gateway for notifications and alerts.

Payment Gateway for secure payment processing.


Overall Flow

Client applications send requests to the API Gateway, which routes them to the appropriate backend services. Services interact with databases and external APIs as needed, ensuring a smooth and reliable ride-sharing experience.




UML Class Diagram

A Class Diagram is a type of UML (Unified Modeling Language) diagram that describes the structure of a system by showing its classes, attributes, methods, and relationships. It provides a visual blueprint of the system, helping developers and stakeholders understand how different parts of the system interact.


Key components of a Class Diagram:

Classes: Represent entities in the system (e.g., User, Ride, Vehicle).

Attributes: Define the properties of a class (e.g., name: String, rideID: int).

Methods (Operations): Functions that a class can perform (e.g., login(), startRide()).

Relationships: Define interactions between classes, such as:

Association: General link between classes

Inheritance: Represents "is-a" relationship

Aggregation & Composition: Represent "has-a" relationships


Purpose:

Clarifies system structure before coding

Helps maintain consistency and scalability

Aligns the development team and stakeholders on the same design vision


Example: In a ride-sharing application, classes like User, Ride, and Vehicle can be modeled with their attributes and methods, showing how users book rides and how vehicles are linked to rides.


🔧 Spring MVC Configuration (WebMvcConfigurer)
📌 Overview

In this project, WebMvcConfigurer is used to customize Spring MVC behavior without disabling Spring Boot’s default auto-configuration.
It helps in configuring CORS, interceptors, static resources, and view routing at the application level.


Implemented Features
1. CORS Configuration

Enables frontend applications (React/Vite) to communicate with backend APIs

Prevents cross-origin request issues

Configured Options:

Allowed origins (e.g., localhost:5173)

Allowed HTTP methods

Credential support

2. Interceptor Configuration

Intercepts HTTP requests before reaching controllers

Used for authentication, authorization, and request logging

Use Cases:

JWT token validation

Request URI logging

3. Role-based access control

View Controller Mapping

Maps URLs directly to views without creating controllers

Useful for static pages like login and dashboard