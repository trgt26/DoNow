# Todo Web Application

A full-stack todo application built with Spring Boot (backend) and Next.js (frontend).

## Project Structure

```
todo/
├── backend/          # Spring Boot application
├── frontend/         # Next.js application
├── README.md         # This file
├── SETUP.md          # Detailed setup guide
├── start.sh          # Quick start script (Linux/macOS)
├── start.bat         # Quick start script (Windows)
└── test-setup.sh     # Test script to verify setup
```

## Features

- Create, read, update, and delete todos
- Mark todos as completed
- Modern, responsive UI
- RESTful API with Swagger documentation
- SQLite database for data persistence
- Real-time updates
- Filter todos by status (All, Active, Completed)

## Tech Stack

### Backend
- Spring Boot 3.x
- Spring Data JPA
- SQLite Database
- Swagger/OpenAPI 3.0
- Maven

### Frontend
- Next.js 14
- TypeScript
- Tailwind CSS
- React Hook Form

## Quick Start

### Prerequisites
- Java 17 or higher
- Node.js 18 or higher
- npm or yarn

### Option 1: Using the start scripts

**Linux/macOS:**
```bash
chmod +x start.sh
./start.sh
```

**Windows:**
```cmd
start.bat
```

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

3. Start the development server:
   ```bash
   npm run dev
   ```

The frontend will start on `http://localhost:3000`

## Accessing the Application

- **Frontend**: http://localhost:3000
- **Backend API**: http://localhost:8080/api/todos
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api-docs

## API Documentation

The API is fully documented with Swagger/OpenAPI 3.0. You can:

1. **View Interactive Documentation**: Visit http://localhost:8080/swagger-ui.html
2. **Test API Endpoints**: Use the Swagger UI to test all endpoints directly
3. **Download OpenAPI Spec**: Access the JSON spec at http://localhost:8080/api-docs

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

- **Database File**: `todo.db` (created automatically in the backend directory)
- **Persistence**: Data persists between application restarts
- **No Setup Required**: SQLite is embedded and requires no additional installation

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

4. **Frontend not connecting to backend**
   - Make sure the backend is running on port 8080
   - Check that CORS is properly configured
   - Verify the API base URL in `frontend/lib/api.ts`

## Testing the Setup

Run the test script to verify everything is working:

```bash
chmod +x test-setup.sh
./test-setup.sh
```

## Development

Both applications support hot reloading for development. Make changes to the code and see them reflected immediately in the running applications.

## Sample Data

The application comes with sample todos pre-loaded:
- Learn Spring Boot
- Build Todo App Frontend
- Implement Authentication
- Write Unit Tests
- Deploy to Production
- Buy groceries (completed)
- Call mom (completed)

## Next Steps

Once the application is running, you can:

1. **Explore the API**: Visit http://localhost:8080/swagger-ui.html to see the interactive API documentation
2. **Test API Endpoints**: Use Swagger UI to test all endpoints directly
3. **Use the Frontend**: Add, edit, and manage todos through the web interface
4. **Filter todos**: Use the filter buttons to view All, Active, or Completed todos
5. **Explore the Database**: The SQLite database file `todo.db` can be opened with any SQLite browser

For detailed setup instructions, see [SETUP.md](SETUP.md). 