# Idejas
**Idejas** is a community-driven platform where users can present ideas, find collaborators, and potentially turn ideas into real projects.

The platform allows users to:
- Publish ideas and receive feedback.
- Team up with other users based on skills, professions, interests, and experience.
- Restrict access to ideas based on user verification levels and required qualifications.
- Create teams and assign different roles to their members.
- Appreciate contributions to the idea made by other users.
- Offer ideas for sale or auction or simply transfer them to other users.

The goal is to create an safe environment where ideas can develop into something more.

## Database
Schema v0.3: <a href="https://dbdiagram.io/d/Idejas_0-3-6b280794458fa74b311543b0" target="_blank">Click me</a>
<br>
Schema v0.2: <a href="https://dbdiagram.io/d/Idejas_0-2-6b0c79b865147998023e272a" target="_blank">Click me</a>
### Database Schema History
| Version | Changes |
|---|---|
| 0.3 | Separated comments from posts; introduced the `comments` table with support for nested replies. |
| 0.2 | Initial schema with posts supporting nested discussions. |

## Documents
Use Case Diagram: [Click me.](https://drive.google.com/file/d/1XZKYvDhhe8F-heKm-0KA5fwFudjFIlbp/view?usp=sharing) 

##  Prerequisites

The following software is required to develop and run the application locally.

| Software | Version | Purpose |
|---|---|---|
| Node.js | v20.20.2 | Frontend development and execution |
| npm | 10.8.2 | Frontend dependency management |
| JDK | 25 (Eclipse Temurin) | Backend development and execution |
| pgAdmin 4 | 9.19 | Frontend dependency management |
| PostgreSQL | 19.0-1 | Database server |
| Git | Latest stable | Version control |

### Troubleshooting: PostgreSQL 19 Binary Path in pgAdmin 4

The current pgAdmin 4 configuration may still reference the PostgreSQL 18 binaries, even when PostgreSQL 19 is installed. This can cause errors when performing operations such as creating database backups or generating ERD diagrams.

**To resolve this issue:**

1. Open **pgAdmin 4**.
2. Navigate to **File → Preferences → Paths → Binary paths**.
3. Locate the PostgreSQL 18 binary path configuration.
4. Change it to point to your PostgreSQL 19 installation directory.

The default Windows installation path is:

```text
C:\Program Files\PostgreSQL\19\bin
```

5. Save the changes and retry the operation.

**Note:** If PostgreSQL is installed in a different directory, use the actual location of its `bin` folder instead.

## Tech Stack

| Technology | Purpose |
|---|---|
| Kotlin | Backend programming language |
| Spring Boot | Backend framework |
| React | Frontend framework |
| PostgreSQL | Relational database |
| pgAdmin | Database administration |
| Gradle | Backend build and dependency management |
| Git | Version control |

<!--## Installation and Setup

### 4.1 Clone the repository

```bash
git clone <repository-url>
cd idejas
```

### 4.2 Backend setup

Navigate to the backend directory:

```bash
cd backend
```

 TODO: Confirm required JDK version 
- Backend setup details:
- Spring Boot configuration: 
- Backend port: 
- Additional setup: 

### 4.3 Frontend setup

Navigate to the frontend directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

Frontend setup details:
- Frontend port: 
- API base URL: 
- Additional setup: 

### 4.4 Database setup

1. Install and start PostgreSQL.
2. Create the application database.
3. Configure database connection details.
4. Execute the database schema or let the configured migration tool create the required tables.

Database details:
- Database name: 
- PostgreSQL version: 
- Schema initialization method: 
- Migration tool: 

## 5. Environment Variables

Environment variables are used to store configuration values and sensitive information outside the source code.

Example configuration:

### Backend

```env
DB_URL=jdbc:postgresql://localhost:5432/idejas
DB_USERNAME=
DB_PASSWORD=

# Authentication
JWT_SECRET=

# Additional configuration
```

### Frontend

```env
VITE_API_BASE_URL=http://localhost:<backend-port>
```

**Important:** Never commit actual passwords, secret keys, or other sensitive configuration values to version control. Provide an `.env.example` file containing placeholder values instead.

## 6. Running the Application

For local development, the application consists of three main components:

1. **PostgreSQL** – Stores application data.
2. **Backend** – Handles business logic, authentication, authorization, and database communication.
3. **Frontend** – Provides the user interface and communicates with the backend through its API.

Recommended startup order:

1. Start PostgreSQL.
2. Start the Spring Boot backend.
3. Start the React frontend.

Once all components are running, access the application through the frontend development URL:

```text
http://localhost:<frontend-port>
```

Additional instructions:
- Default development account: 
- API documentation URL: 
- Troubleshooting: 

## 7. Project Structure

The repository is organized into separate backend and frontend applications.

```text
idejas/
│
├── backend/
│   └── idejas-api/
│       ├── src/
│       │   ├── main/
│       │   │   ├── kotlin/
│       │   │   └── resources/
│       │   └── test/
│       ├── build.gradle.kts
│       └── ...
│
├── frontend/
│   ├── src/
│   ├── public/
│   ├── package.json
│   └── ...
│
├── database/
│   ├── schema/
│   ├── documentation/
│   └── ...
│
├── .gitignore
└── README.md
```

### Backend
Contains the Kotlin and Spring Boot application, including business logic, API endpoints, database access, authentication, and authorization.

### Frontend
Contains the React application, including UI components, pages, routing, and communication with the backend API.

### Database
Contains SQL scripts, database schema definitions, and database documentation.

---

**Documentation status:** Initial draft. Some technical decisions, software versions, configuration details, and deployment instructions are yet to be finalized.-->
