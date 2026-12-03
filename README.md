# Real Estate Leads API

A RESTful backend application built using **Java Spring Boot** and **PostgreSQL** to manage real estate leads. The API supports lead creation, retrieval, filtering, pagination, and status updates with validation and API key authentication.

## Tech Stack

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- PostgreSQL (Supabase)
- Maven
- JUnit 5 and Mockito

## Features

- Create and manage real estate leads.
- Retrieve leads by ID.
- Filter leads by status and source.
- Pagination support for lead listings.
- Canadian phone number validation and normalization.
- Duplicate phone number prevention.
- Lead status transition validation.
- Notes update support.
- API key authentication using the `x-api-key` header.
- Centralized exception handling.

## Project Structure

```text
src/
├── main/
│   ├── java/com/amani/real_estate_leads_api/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── entity/
│   │   ├── enums/
│   │   ├── exception/
│   │   ├── repository/
│   │   └── service/
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/amani/real_estate_leads_api/
        └── service/
            └── LeadServiceTest.java
```

## Prerequisites

- Java 21
- PostgreSQL database
- Git

## Setup and Run

1. Clone the repository:

```bash
git clone https://github.com/Amani1234kakara/real-estate-leads-api.git
cd real-estate-leads-api
```

2. Create a `.env` file in the project root using `.env.example` as a reference.

3. Configure your database credentials and API key in `.env`:

```env
DB_URL=your_database_url
DB_USERNAME=your_database_username
DB_PASSWORD=your_database_password
API_KEY=your_secret_api_key
```

4. Ensure the database table is created using `schema.sql`.

5. Run the application:

**Windows:**
```powershell
.\mvnw.cmd spring-boot:run
```

**Linux/macOS:**
```bash
./mvnw spring-boot:run
```

The application runs on port `9000` by default.

## API Endpoints

All endpoints require the `x-api-key` request header.

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/leads` | Create a lead |
| GET | `/api/leads` | Get leads with filters and pagination |
| GET | `/api/leads/{id}` | Get a lead by ID |
| PATCH | `/api/leads/{id}` | Update lead status and notes |

### Example Request Header

```http
x-api-key: YOUR_SECRET_API_KEY
```

### Example Create Lead Request

```json
{
  "name": "John Smith",
  "phone": "4165551234",
  "email": "john@example.com",
  "source": "website",
  "budget": 750000,
  "looking_for": "2-bedroom apartment",
  "notes": "Interested in downtown properties"
}
```

### Lead Status Values

- `new`
- `contacted`
- `qualified`
- `closed_won`
- `closed_lost`

### Filtering and Pagination

Example:

```http
GET /api/leads?status=new&source=website&page=0&size=10
```

## Deployment

- Backend (Render): https://real-estate-leads-api.onrender.com
- API Proxy (Vercel): https://real-estate-leads-api-pi.vercel.app

All API endpoints are protected using the `x-api-key` header.

## Database

The application uses PostgreSQL hosted on Supabase.

The database creation script is available in `schema.sql`.

Database credentials and API keys are managed through environment variables and are not committed to the repository.

## Running Tests

Run the test suite using:

**Windows:**
```powershell
.\mvnw.cmd test
```

**Linux/macOS:**
```bash
./mvnw test
```

The project includes JUnit 5 and Mockito tests covering lead creation, duplicate detection, phone validation, retrieval, filtering, updates, status transitions, and empty update requests.

## Design Decisions

- Spring Data JPA is used for database operations.
- DTOs separate API request and response data from database entities.
- Enums maintain consistent lead sources and statuses.
- Service-layer validation handles business rules.
- API key authentication protects API endpoints.
- Pagination supports efficient lead retrieval.

## AI Usage

AI tools were used as development assistance for understanding requirements, exploring implementation approaches, and troubleshooting issues. The generated suggestions were reviewed and adapted during implementation.

## Future Improvements

- Add role-based authentication.
- Add more integration tests.
- Improve API documentation with Swagger/OpenAPI.
- Add advanced lead search and sorting.
