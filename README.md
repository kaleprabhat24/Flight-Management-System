# Flight Management System

A complete flight management application with React frontend and Java/Spring Boot backend.

## Project Structure

```
Flight-management-System/
├── frontend/          # React + Vite frontend application
│   ├── src/
│   ├── public/
│   ├── package.json
│   └── vite.config.js
└── backend/           # Java Spring Boot backend
    ├── src/
    ├── pom.xml
    └── ...
```

## Frontend Setup

Navigate to the frontend folder and install dependencies:

```bash
cd frontend
npm install
npm run dev      # Development server on http://localhost:5174
npm run build    # Production build
npm run lint     # Code quality check
```

### Features
- React 19 with Vite
- Bootstrap 5 responsive UI
- Flight search, add, and delete functionality
- Rupees currency support (₹)
- Docker support included

## Backend Setup

Navigate to the backend folder:

```bash
cd backend
# Build and run the Spring Boot application
mvn spring-boot:run
```

The backend API runs on `http://localhost:8080`

## Docker Deployment

### Frontend with Docker
```bash
cd frontend
docker build -t flight-frontend:latest .
docker run -p 3000:3000 flight-frontend:latest
```

Or using docker-compose:
```bash
cd frontend
docker-compose up --build
```

## API Integration

The frontend communicates with the backend API at:
```
http://localhost:8080/flight
```

Endpoints:
- `GET /flight` - Get all flights
- `GET /flight/carrier/{carrier}` - Search by carrier
- `GET /flight/route/{source}/{destination}` - Search by route
- `GET /flight/price/{minPrice}/{maxPrice}` - Search by price range
- `POST /flight` - Add new flight
- `DELETE /flight/{code}` - Delete flight

## Technologies Used

### Frontend
- React 19.2.6
- Vite 8.0.14
- Bootstrap 5.3.0
- Axios 1.16.1
- ESLint

### Backend
- Java
- Spring Boot
- MySQL

## Development

```bash
# Frontend development
cd frontend
npm run dev

# Backend development
cd backend
mvn spring-boot:run
```

## Build for Production

### Frontend
```bash
cd frontend
npm run build
npm run preview
```

### Backend
```bash
cd backend
mvn clean package
java -jar target/flight-service-1.0.0.jar
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Submit a pull request

## License

This project is open source and available under the MIT License.
