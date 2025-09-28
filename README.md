# hotel_reservation_system_project

The Hotel Reservation System is a full-stack app where users can securely register, log in, and manage bookings. Built with Spring Boot, Thymeleaf, HTML/CSS/JS, it offers create/edit/delete reservations, real-time pricing, form validation, encrypted passwords, role-based access, and MySQL integration.

Frontend Description:-
The frontend of the system is developed with Thymeleaf, HTML, CSS, and JavaScript, providing a responsive and interactive user interface.

1. Sign In & Sign Up Module

Files:

* `signin_signup_forms.html`
* `signin_signup_forms.css`
* `signin_signup_forms.js`

Features:

* Dual panels: Sign In (existing users) & Sign Up (new users).
* Form validation for required fields and password confirmation.
* Displays success/error messages (signup success, logout, invalid credentials).
* AJAX-based signup to avoid full page reload.
* Stylish overlay animation for switching between forms.

-----

2. Home Page Module

Files:

* `home.html`
* `home.css`
* `home.js`

Features:

* Header with navigation: Home, Rooms, Services, Reviews, About.
* Hero banner with parallax mouse-move effect.
* Action buttons: New Reservation, View Reservations, Sign Out.
* Hotel Rooms showcase (Single, Double, Family, Suites).
* Services section: Room service, Breakfast, Parking, Spa.
* Customer Reviews Carousel with scrollable images.
* Footer with contact info and social links.
* JavaScript functionalities:

  * Parallax hero text.
  * Review carousel scrolling.
  * Dynamic reservation price calculation.

-----

3. New Reservation Form Module

Files:

* `new_reservation_form.html`
* `new_reservation_form.css`
* `new_reservation_form.js`

Features:

* Detailed booking form: select room type, number of days, rooms, adults, children, buffet option, arrival date.
* Live price calculation updates as the form is filled.
* Automatic date formatting (yyyy-MM-dd).
* Prevents submission if price is zero.
* Footer with developer info.

-----

4. Reservation List Module

Files:

* `your_reservations_list.html`
* `your_reservations_list.css`
* `your_reservations_list.js`

Features:

* Displays reservations fetched from the backend with details:
  * Reservation ID, Room type, Stay duration, Rooms, Adults, Children, Buffet, Arrival date, Total price.
* Actions: Edit (navigates to edit form) and Delete (AJAX request without page reload).
* Confirmation popup before deletion.
* Footer with contact and social media details.

-----

Backend Description:-

The backend is powered by Spring Boot and provides robust management, authentication, and database integration.

Technology Stack:

* Spring Boot (v3.5.6) – application structure.
* Spring Security – authentication & authorization.
* Spring Data JPA & Hibernate – database operations.
* MySQL – relational database.
* Thymeleaf – server-side rendering for frontend integration.

-----

Core Features:-

User Management:

* Secure registration with validation and password encryption.
* Session-based login and authentication.

Reservation Management:

* Create, view, edit, and delete reservations.
* Reservations linked to authenticated users.

Security:

* Custom login page (`/signin`).
* Role-based access control.
* Passwords stored securely using BCrypt.

Database Integration:

* Automatic table creation and updates (`hibernate.ddl-auto=update`).
* Entities: `User` ↔ `Reservation` (One-to-Many relationship).

-----

Project Structure:-

1. Main Application:

   * `HotelReservationSystemProjectApplication.java` – Entry point of the application.

2. Security Layer:

   * `SecurityConfig.java` – Configures Spring Security, custom login, public resource access, password encryption, CSRF settings.
   * `CustomUserDetailsService.java` – Loads user details for authentication.

3. Controllers:

   * `AuthController.java` – Handles signup API (`/api/auth/signup`).
   * `HomeController.java` – Manages navigation endpoints (`/signin`, `/home`, `/new_reservation_form`, `/your_reservations`).
   * `ReservationController.java` – Handles reservation operations for authenticated users.
   * `ApiReservationController.java` – Reservation API operations linked to logged-in users.

4. DTOs:

   * `SignupRequest.java` – Binds signup form data: username, email, password, confirmPassword.

5. Entities:

   * `User.java` – User entity with unique email and username.
   * `Reservation.java` – Reservation entity with room, date, people, buffet, price details; linked to User.

6. Repositories:

   * `UserRepository.java` – Extends `JpaRepository<User, Long>`; queries by email or username.
   * `ReservationRepository.java` – Extends `JpaRepository<Reservation, Integer>`; queries by user ID.

7. Services:

   * `UserService.java` – Registers users, checks for duplicates, finds users.
   * `ReservationService.java` – Saves, updates, deletes reservations; retrieves reservations by user.

8. Configuration:

   * `application.properties` – MySQL connection, Hibernate settings, server port (8082).
   * `pom.xml` – Spring Boot dependencies, MySQL driver, DevTools, testing modules; Java 17.

-----

System Flow:-

1. User Registration:

   * User submits signup → `AuthController` → `UserService` → saves encrypted user.

2. User Login:

   * Login via `/signin` → authenticated by `CustomUserDetailsService`.

3. Reservation Creation:

   * Logged-in user submits form → `ApiReservationController` → linked to authenticated user.

4. View Reservations:

   * User visits `/reservations` → `ReservationController` → fetches reservations by user ID.

5. Edit/Delete Reservations:

   * Requests handled by `ReservationService` → updates database accordingly.

-----

This README provides a comprehensive overview of the Hotel Reservation System Project, highlighting both its interactive frontend and secure, robust backend.
