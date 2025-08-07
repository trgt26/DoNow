# Todo Application Setup Guide

This guide will help you set up and run the full-stack todo application with SQLite database and Swagger API documentation.

## Prerequisites

Before you begin, make sure you have the following installed:

- **Java 17 or higher** - Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or use OpenJDK
- **Node.js 18 or higher** - Download from [nodejs.org](https://nodejs.org/)
- **npm** (comes with Node.js) or **yarn**

## Quick Start

### Option 1: Using the start script (Linux/macOS)

1. Make the start script executable:
   ```bash
   chmod +x start.sh
   ```

2. Run the application:
   ```bash
   ./start.sh
   ```

This will automatically:
- Install frontend dependencies
- Start the Spring Boot backend with SQLite database
- Start the Next.js frontend
- Open the application in your browser

### Option 2: Manual setup

#### Backend Setup

1. Navigate to the backend directory:
   ```bash
   cd backend
   ```

2. Run the Spring Boot application:
   ```bash
   # On Linux/macOS:
   ./mvnw spring-boot:run
   
   # On Windows:
   mvnw.cmd spring-boot:run
   ```

The backend will start on `http://localhost:8080`

#### Frontend Setup

1. Open a new terminal and navigate to the frontend directory:
   ```bash
   cd frontend
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Run the development server:
   ```bash
   npm run dev
   ```

The frontend will start on `http://localhost:3000`

## Accessing the Application

- **Frontend**: http://localhost:3000
- **Backend API**: http://localhost:8080/api/todos
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api-docs

## Features

### Backend Features
- RESTful API with Spring Boot
- Spring Data JPA with SQLite database
- Swagger/OpenAPI 3.0 documentation
- Input validation
- CORS configuration for frontend integration
- Persistent data storage with SQLite

### Frontend Features
- Modern React/Next.js interface
- TypeScript for type safety
- Tailwind CSS for styling
- React Hook Form for form handling
- Real-time updates
- Filter todos by status (All, Active, Completed)
- Edit and delete functionality
- Responsive design

## API Documentation

The API is fully documented with Swagger/OpenAPI 3.0:

### Interactive Documentation
Visit http://localhost:8080/swagger-ui.html to:
- View all available endpoints
- Test API calls directly from the browser
- See request/response schemas
- Understand API parameters and responses

### OpenAPI Specification
Access the machine-readable API specification at http://localhost:8080/api-docs

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/todos` | Get all todos |
| GET | `/api/todos/{id}` | Get a specific todo |
| POST | `/api/todos` | Create a new todo |
| PUT | `/api/todos/{id}` | Update a todo |
| PATCH | `/api/todos/{id}/toggle` | Toggle todo completion |
| DELETE | `/api/todos/{id}` | Delete a todo |

## Database

The application uses **SQLite** for data persistence:

### SQLite Database
- **Database File**: `todo.db` (created automatically in the backend directory)
- **Persistence**: Data persists between application restarts
- **No Setup Required**: SQLite is embedded and requires no additional installation
- **Sample Data**: Automatically loaded on first startup

### Database Management
- **Reset Database**: Delete the `todo.db` file to start fresh
- **View Database**: Use any SQLite browser to open `todo.db`
- **Backup**: Simply copy the `todo.db` file to backup your data

## Development

### Backend Development
- The application uses Spring Boot 3.x with Java 17
- SQLite database provides persistent storage
- JPA/Hibernate handles database operations
- Swagger annotations provide comprehensive API documentation
- The application automatically creates tables on startup

### Frontend Development
- Next.js 14 with App Router
- TypeScript for type safety
- Tailwind CSS for styling
- React Hook Form for form handling
- Axios for API communication

## Troubleshooting

### Common Issues

1. **SQLite database issues**
   - The database file `todo.db` is created automatically
   - If you need to reset the database, simply delete the `todo.db` file
   - The application will recreate the database with sample data on next startup

2. **Swagger UI not accessible**
   - Make sure the backend is running on port 8080
   - Check that the springdoc dependency is properly loaded
   - Try accessing http://localhost:8080/swagger-ui.html

3. **Port already in use**
   - Make sure ports 8080 and 3000 are not being used by other applications
   - Stop any running instances of the application

4. **Java version issues**
   - Ensure you have Java 17 or higher installed
   - Check with: `java -version`

5. **Node.js version issues**
   - Ensure you have Node.js 18 or higher installed
   - Check with: `node --version`

6. **Frontend not connecting to backend**
   - Make sure the backend is running on port 8080
   - Check that CORS is properly configured
   - Verify the API base URL in `frontend/lib/api.ts`

## Project Structure

```
todo/
├── backend/                          # Spring Boot application
│   ├── src/main/java/
│   │   └── com/example/todobackend/
│   │       ├── controller/           # REST controllers with Swagger annotations
│   │       ├── model/               # JPA entities with schema documentation
│   │       ├── repository/          # Data access layer
│   │       ├── service/             # Business logic
│   │       └── config/              # Configuration classes
│   ├── src/main/resources/
│   │   └── application.properties   # Configuration with SQLite and Swagger
│   ├── todo.db                      # SQLite database file (created automatically)
│   └── pom.xml                     # Maven dependencies
├── frontend/                        # Next.js application
│   ├── app/                        # Next.js App Router
│   ├── components/                 # React components
│   ├── lib/                       # Utility functions
│   ├── types/                     # TypeScript types
│   └── package.json               # Node.js dependencies
├── README.md                      # Project overview
├── SETUP.md                       # This setup guide
├── start.sh                       # Quick start script
├── start.bat                      # Windows start script
└── test-setup.sh                  # Test script
```

## Next Steps

Once the application is running, you can:

1. **Explore the API**: Visit http://localhost:8080/swagger-ui.html to see the interactive API documentation
2. **Test API Endpoints**: Use Swagger UI to test all endpoints directly
3. **Use the Frontend**: Add, edit, and manage todos through the web interface
4. **Filter todos**: Use the filter buttons to view All, Active, or Completed todos
5. **Explore the Database**: The SQLite database file `todo.db` can be opened with any SQLite browser
6. **Develop**: Both applications support hot reloading for development

## Contributing

To contribute to this project:

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is open source and available under the MIT License. 