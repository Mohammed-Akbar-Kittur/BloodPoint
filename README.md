# BloodPoint 🩸

<img width="1283" height="1600" alt="WhatsApp Image 2027-01-01 at 11 41 41 PM" src="https://github.com/user-attachments/assets/8338b2fb-e8ec-420b-a3d0-16756afd81fa" />


**Connecting Donors. Saving Lives.**

A Voluntary Blood Donor Registry for Hospitals and Patients in Need

## Live Demo

👉 **https://blood-donor-app-qf13.onrender.com**

## About the Project

BloodPoint is a blood donor web application built using Java and Spring Boot.

In emergency situations, finding a blood donor of the required blood group is often very difficult and time-consuming. People usually depend on phone calls, messages, and personal contacts to search for a donor. BloodPoint is created to make this process easier through a simple web application.

In BloodPoint, a person who is willing to donate blood can register as a blood donor. The donor's details are saved in an online PostgreSQL database. After that, whenever a person needs blood, they can open the BloodPoint application, select the required blood group, and find registered donors along with their mobile numbers and cities.

This project is fully deployed online on Render. It is not limited to a local computer. Anyone with the live link can open and use the application from anywhere.

## Problem

- Finding a blood donor in an emergency is difficult.
- People do not always know who is ready to donate blood.
- Donor details are not available at one common place.
- Searching for a donor through calls and messages takes a lot of time.

## Solution

BloodPoint provides one common platform for blood donors and people who need blood.

- Donors register themselves in the application.
- Their details are stored in an online database.
- People who need blood select a blood group and find donors.
- Donors can also be filtered by city.
- Registered donors can update or remove their details anytime.

## Who Can Use This Application?

### 1. Blood Donors
Any person who wants to donate blood can register as a blood donor.

### 2. People Who Need Blood
Any person who is searching for a blood donor can find registered donors by blood group and city.

## Features

### 1. Register as a Donor
A donor registers by entering:
- Full name
- Blood group
- Country and mobile number
- City

After registration, the details are saved in the Neon PostgreSQL database.

### 2. Find Donors by Blood Group
The home page shows all 8 blood groups as buttons:
- A+, A-, B+, B-, O+, O-, AB+, AB-

Tapping any blood group shows all registered donors of that group, with their name, blood group, mobile number, and city.

### 3. Search Donors by City
On the donor page, donors can be filtered by city. The city list is automatically created from the cities of registered donors of that blood group. The user can also select **All Cities** to see every donor of that group.

### 4. International Mobile Numbers
Donors from different countries can register. Country codes supported in the application:
- India (+91), Pakistan (+92), Bangladesh (+880), Nepal (+977), Sri Lanka (+94)
- UAE (+971), Saudi Arabia (+966), Qatar (+974), Kuwait (+965), Oman (+968)
- USA (+1), Canada (+1), UK (+44), Australia (+61), Singapore (+65), Malaysia (+60)

### 5. Mobile Number Validation
The application checks that the mobile number has the correct number of digits for the selected country. For example, 10 digits for India and 8 digits for Qatar. If the number is wrong, an **Invalid Mobile Number** message is shown.

### 6. Update Your Details
An already registered donor can update their name, blood group, or city by entering their registered mobile number.

### 7. Remove Registration
A donor can completely remove their registration from the application using their registered mobile number.

### 8. Help Page
The application has a **Help: How to Use** page that explains in simple steps:
- How to register as a donor
- How to find blood donors
- How to update or remove details
- Important things to remember, like donating again only after 3 months and always donating at a hospital or blood bank

### 9. Duplicate Registration Handling
The mobile number is the primary key in the database, so one mobile number can have only one registration. Registering again with the same mobile number updates the old details instead of creating a duplicate.

## How to Use

### If You Want to Donate Blood
1. Open the BloodPoint live link.
2. Tap **Register as a Donor**.
3. Write your full name.
4. Select your blood group.
5. Select your country and write your mobile number.
6. Write your city and tap **Register**.

### If You Need Blood
1. Open the BloodPoint live link.
2. Tap the blood group you need, for example **A+**.
3. Select your city and tap **Search**, or keep it on **All Cities**.
4. Donors of that group will appear with their mobile numbers.
5. Call the donor and tell them the hospital name and how much blood is needed.

### To Change or Remove Your Details
1. Tap **Already Registered? Update Your Details** on the home page.
2. Enter the mobile number you registered with.
3. Tap **Update Details** to change your name, blood group, or city.
4. Tap **Remove My Registration** to delete your details completely.

## Tech Stack

### Backend
- **Java** - The main programming language used to develop this application.
- **Spring Boot** - The Java framework used to build and run the web application.
- **Spring Web** - Used to create the web pages and handle user requests through a REST controller (`@RestController`) with `@GetMapping` endpoints.
- **Spring JDBC (`JdbcTemplate`)** - Used to connect the application with the database and run SQL queries for saving, searching, updating, and deleting donor details.

### Frontend
- **HTML** - Used to create the structure of all pages like the home page, registration form, donor list, and help page.
- **CSS** - Used for designing the application, including the red theme, blood group buttons, donor cards, forms, and image gallery. The HTML and CSS are generated directly from the Java controller.
- **Unsplash Images** - Used for the hero image and the "Every Drop Counts" image gallery on the home page.

### Database
- **PostgreSQL** - The relational database used to store registered blood donor details.
- **Neon** - The cloud platform where the PostgreSQL database is hosted online.
- **SQL** - Used to create the donors table and to insert, search, update, and delete donor records.

### Deployment and Version Control
- **Docker** - A `Dockerfile` is written for this project to package the Spring Boot application into a Docker container, so the application runs in the same environment everywhere.
- **GitHub** - Used to store and manage the complete project code online.
- **Render** - The cloud platform used to deploy the application using the Dockerfile and make it live on the internet.

## Database Structure

The application uses a single table named `donors`:

| Column | Type | Description |
| --- | --- | --- |
| `name` | VARCHAR(100) | Full name of the donor |
| `blood_group` | VARCHAR(30) | Blood group of the donor |
| `mobile` | VARCHAR(20) | Mobile number with country code (Primary Key) |
| `city` | VARCHAR(100) | City of the donor |

## Application Pages and Endpoints

| Endpoint | Description |
| --- | --- |
| `/` | Home page with blood group selection |
| `/register` | Donor registration form |
| `/save` | Saves the donor details in the database |
| `/donor/{group}` | Shows donors of the selected blood group, with city search |
| `/remove` | Page to update or remove registration |
| `/update` | Opens the donor details for editing |
| `/delete` | Removes the donor registration |
| `/help` | Help page explaining how to use the application |

## Application Flow

1. The user opens the BloodPoint application from the Render live link.
2. The request goes to the Spring Boot application running in a Docker container on Render.
3. The application connects to the PostgreSQL database hosted on Neon using `JdbcTemplate`.
4. Donor details are saved in or fetched from the database using SQL queries.
5. The result is shown back to the user as an HTML page in the browser.

User → Render (Docker Container running Spring Boot) → Neon (PostgreSQL Database)

## Database Connection

The application is connected to the Neon PostgreSQL database using environment variables.

Database credentials like username and password are not written directly inside the code. This is done for safety, because the project code is available on GitHub. Instead, the credentials are stored securely as environment variables in Render, and the application reads them at the time of running.

## Environment Variables

| Variable | Description |
| --- | --- |
| `DB_URL` | JDBC connection URL of the Neon PostgreSQL database |
| `DB_USERNAME` | Username of the Neon PostgreSQL database |
| `DB_PASSWORD` | Password of the Neon PostgreSQL database |
| `DATABASE_URL` | Connection URL of the Neon PostgreSQL database |

The `DB_URL` is provided in JDBC format:

jdbc:postgresql://your-host.neon.tech/your-database?sslmode=require

Here, `sslmode=require` is used because Neon requires a secure SSL connection.

## Deployment Process

1. The BloodPoint application was developed using Java and Spring Boot.
2. A `Dockerfile` was written to package the application into a Docker container.
3. The project code was pushed to a GitHub repository.
4. A PostgreSQL database was created on Neon.
5. The application was connected to the Neon database using environment variables.
6. A web service was created on Render and connected to the GitHub repository.
7. The database environment variables were added in Render.
8. Render built the Docker image from the `Dockerfile` and deployed the application.
9. After successful deployment, the application became live on the public Render link.

## Author

**Mohammed Akbar Kittur**

- GitHub: [@MohammedAkbarKittur](https://github.com/MohammedAkbarKittur)
