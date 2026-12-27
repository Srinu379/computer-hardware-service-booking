> **Portfolio demo branch.** See [demo deployment instructions](deploy/README.md). No live email, registration or password reset; synthetic data only. Original learning-project behavior is retained on master.

# Computer Hardware Service Booking System

A Java-based web application that digitizes hardware service requests and provides separate customer and administrator workflows for booking, viewing, and organizing service records.

## Problem statement

Manual service registers make it difficult to retain customer information, retrieve previous requests, and monitor pending and completed services. This project centralizes those records in a web application.

## Implemented features

### Customer workflow
- Account registration with email OTP verification and duplicate-email checks.
- Customer login and service selection.
- Submit a service request with the issue type and description.
- Retrieve customer-specific service history, timestamps, and request status.
- Submit contact messages that are recorded against the customer ID.
- Email OTP-based password recovery.

### Administrator workflow
- Separate administrator login and dashboard.
- Dashboard counts for total, pending, and completed requests.
- View all requests or filter by pending/completed status.
- Search service records by customer email.
- Send emails using JavaMailSender.
- View account information and change the administrator password.

The application displays and filters stored service statuses; an administrator-facing status-update operation is not currently implemented.

### Data handling and validation
- Parameterized SQL queries using Spring JdbcTemplate.
- SQL joins connecting customer details to service requests.
- DTO-based form binding, Jakarta Validation annotations, and JSP validation messages.
- Custom login validation and session management with a 30-minute inactivity timeout.

## Technology stack

| Layer | Technologies |
| --- | --- |
| Backend | Java 17, Spring MVC 6.0.9, Spring IoC |
| Database access | Spring JDBC, JdbcTemplate, BeanPropertyRowMapper |
| Database | MySQL |
| View | JSP, JSTL, HTML, CSS |
| Email | JavaMailSender, Jakarta Mail |
| Build | Maven (WAR packaging) |
| Runtime configuration | Apache Tomcat 10.1 / Jakarta Servlet |

Authentication uses custom application logic rather than Spring Security. A Dockerfile is included as historical deployment configuration, not a core application feature.

## Architecture

The application follows Spring MVC with controllers, DTOs, a DAO interface and implementation, helper classes, and server-rendered JSP views.

```mermaid
flowchart LR
    A[Customer / Administrator] --> B[Spring MVC controllers]
    B --> C[DTOs and validation helpers]
    B --> D[DAO / JdbcTemplate]
    D --> E[(MySQL)]
    B --> F[JavaMailSender]
    D --> B
    B --> G[JSP views]
```

Controllers handle request routing, booking, authentication, and dashboard logic. DTOs transfer form and database data. The DAO implementation manages SQL queries, joins, counts, inserts, and password-related database operations. Helper classes handle OTP generation, validation, and email.

## Project structure

```text
src/main/java/hardware/service/booking/
├── controllers/    # Booking, login, registration and administrator workflows
├── DAO/            # UserDao, UserDaoImpl and mail sender configuration
├── DTO/            # Form and database data objects
└── servicelayer/   # Validation, OTP and email helpers

src/main/webapp/
├── WEB-INF/
│   ├── views/      # JSP pages
│   ├── beans.xml   # Spring configuration
│   └── web.xml     # DispatcherServlet configuration
└── resources/      # CSS assets

pom.xml
Dockerfile
```

## Database design

The following logical tables and columns are referenced by the application's queries. A standalone SQL schema or migration script is not currently included.

| Table | Purpose / key fields |
| --- | --- |
| `users` | Customer ID, email, username and account information |
| `Ausers` | Administrator ID, email, username and account information |
| `issues` | Request ID, customer ID, issue, description, creation timestamp and status |
| `messages` | Message ID, customer ID and message content |

The `userid` field associates service requests and contact messages with customers. SQL joins combine customer and request data; aggregate queries calculate the dashboard counts.

## Booking workflow

1. A customer signs in and selects a hardware service.
2. The customer submits the request form with the issue and description.
3. The controller validates the form, retrieves the customer identifier, and inserts the request.
4. The customer can retrieve their own service history.
5. Administrators can view the stored requests, filter by status, and search by customer email.

## Local development

Prerequisites: JDK 17, Maven, MySQL and a Jakarta-compatible Tomcat 10.1 installation.

```bash
git clone https://github.com/Srinu379/computer-hardware-service-booking.git
cd computer-hardware-service-booking
mvn clean package
```

Create a MySQL database and provision the required tables using the DAO queries and logical table overview above. Configure these environment variables before starting Tomcat:

```text
SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/your_database
SPRING_DATASOURCE_USERNAME=your_username
SPRING_DATASOURCE_PASSWORD=your_password
```

Deploy `target/Hardware-Service-Booking.war` to Tomcat. The generated context path is normally `/Hardware-Service-Booking` unless deployed as ROOT. Email-based features require mail configuration suitable for a local development environment; never commit real credentials.

The Dockerfile is included for historical deployment configuration. Its WAR filename must be aligned with the Maven output before using it to build an image.

## Project scope and future improvements

This is an educational application, not a production-ready service platform.

- Add a controlled service status-update workflow.
- Strengthen authentication, authorization, and secret management.
- Improve validation, error handling, and pagination.
- Add notifications, database migrations, and automated tests.

## Author

**Vanam Srinivas**

- [GitHub](https://github.com/Srinu379)
- [LinkedIn](https://linkedin.com/in/srinivas-vanam-79a72829b)
