# ✈️ Flight Management System

A full-stack **Flight Management System** built using **React + Vite** for the frontend and **Java Spring Boot** for the backend.
This project provides a modern UI for managing flights along with powerful REST APIs for backend operations.

---

# 🚀 Features

## Frontend Features

* ⚛️ Built with **React 19 + Vite**
* 🎨 Responsive UI using **Bootstrap 5**
* 🔍 Search flights by:

  * Carrier
  * Route
  * Price Range
* ➕ Add new flights
* ❌ Delete existing flights
* 💰 Indian Rupee (₹) currency support
* ⚡ Fast and optimized frontend build
* 🐳 Docker support included

## Backend Features

* ☕ Java + Spring Boot REST API
* 🗄️ MySQL database integration
* 📦 Layered architecture:

  * Controller
  * Service
  * Repository
  * Entity
* 🔄 CRUD operations for flights
* 🌐 RESTful API endpoints
* 🧪 Maven build support

---

# 🛠️ Tech Stack

## Frontend

| Technology | Version |
| ---------- | ------- |
| React      | 19      |
| Vite       | 8       |
| Bootstrap  | 5       |
| Axios      | Latest  |
| ESLint     | Latest  |

## Backend

| Technology  | Version |
| ----------- | ------- |
| Java        | 21      |
| Spring Boot | 3.x     |
| Maven       | Latest  |
| MySQL       | 8+      |

---

# 📂 Project Structure

```bash
Flight-management-System/
│
├── frontend/
│   ├── public/
│   ├── src/
│   ├── package.json
│   ├── vite.config.js
│   └── Dockerfile
│
├── backend/
│   ├── src/
│   ├── pom.xml
│   ├── mvnw
│   └── Dockerfile
│
└── README.md
```

---

# ⚙️ Frontend Setup

## 1️⃣ Navigate to frontend

```bash
cd frontend
```

## 2️⃣ Install dependencies

```bash
npm install
```

## 3️⃣ Start development server

```bash
npm run dev
```

Frontend will run at:

```bash
http://localhost:5174
```

---

# ⚙️ Backend Setup

## 1️⃣ Navigate to backend

```bash
cd backend
```

## 2️⃣ Run Spring Boot application

### Windows

```bash
mvnw spring-boot:run
```

### Linux / Mac

```bash
./mvnw spring-boot:run
```

Backend API will run at:

```bash
http://localhost:8080
```

---

# 🔗 API Endpoints

Base URL:

```bash
http://localhost:8080/flight
```

| Method | Endpoint                               | Description                   |
| ------ | -------------------------------------- | ----------------------------- |
| GET    | `/flight`                              | Get all flights               |
| GET    | `/flight/carrier/{carrier}`            | Search flights by carrier     |
| GET    | `/flight/route/{source}/{destination}` | Search flights by route       |
| GET    | `/flight/price/{minPrice}/{maxPrice}`  | Search flights by price range |
| POST   | `/flight`                              | Add a new flight              |
| DELETE | `/flight/{code}`                       | Delete a flight               |

---

# 🐳 Docker Support

## Frontend Docker Build

```bash
cd frontend

docker build -t flight-frontend .

docker run -p 3000:3000 flight-frontend
```

---

## Backend Docker Build

```bash
cd backend

docker build -t flight-backend .

docker run -p 8080:8080 flight-backend
```

---

# 🧪 Development Commands

## Frontend

```bash
npm run dev
npm run build
npm run lint
npm run preview
```

## Backend

```bash
mvnw spring-boot:run
mvnw clean package
```

---

# 📸 Application Modules

* Flight Listing
* Flight Search
* Route Filtering
* Carrier Filtering
* Price Range Filtering
* Flight Creation
* Flight Deletion

---

# 🌟 Highlights

✅ Full Stack Application
✅ REST API Integration
✅ Modern Responsive UI
✅ Docker Ready
✅ Clean Project Structure
✅ Beginner Friendly
✅ Production Build Support

---

# 🤝 Contributing

Contributions are welcome!

## Steps to contribute:

1. Fork the repository
2. Create a new feature branch
3. Commit your changes
4. Push the branch
5. Open a Pull Request

---

# 📄 License

This project is licensed under the **MIT License**.

---

# 👨‍💻 Author

Developed as a full-stack flight management project using React and Spring Boot.
