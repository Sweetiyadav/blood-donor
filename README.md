# Blood Donor Management System

A full-stack web application built with **Java Spring Boot** to connect blood donors with recipients, manage blood requests, and streamline donor searches.

## Features
- **User Authentication & Security:** Secure registration and login with OTP verification (`OtpService` & `EmailService`) and Spring Security.
- **Donor Management:** Add, update, and view donor profiles and availability.
- **Advanced Donor Search:** Search donors by blood group, gender, city, and address.
- **Blood & Donation Requests:** Create, track, and manage blood requests and donation requests.
- **Web Interface:** Responsive HTML/CSS pages for dashboard, donor profiles, registration, login, and search.

## Tech Stack
- **Backend:** Java, Spring Boot, Spring Security, Spring Data JPA
- **Frontend:** HTML, CSS, JavaScript (Thymeleaf templates)
- **Database:** MySQL
- **Build Tool:** Maven

## Project Structure
- `src/main/java/com/example/donor/config` – Security configuration
- `src/main/java/com/example/donor/Controller` – REST and page controllers
- `src/main/java/com/example/donor/entity` – JPA entity models (`User`, `Donor`, `BloodGroup`, `BloodRequest`, `DonationRequest`)
- `src/main/java/com/example/donor/repository` – Database repositories
- `src/main/java/com/example/donor/service` – Business logic, email, and OTP services
- `src/main/resources/templates` – HTML views (`index`, `dashboard`, `register`, `login-here`, `search`, `profile`)
- `src/main/resources/static` – CSS and image assets

## How to Run Locally
1. Clone the repository:
   ```bash
   git clone [https://github.com/Sweetiyadav/blood-donor.git](https://github.com/Sweetiyadav/blood-donor.git)
   cd blood-donor
