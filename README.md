# Library Management System

A full-stack application designed to manage a library's book inventory. This project features a robust Java Spring Boot backend and a modern React frontend.

## 🏗️ Project Structure

The repository is divided into two main parts:

- `book_service/`: The backend REST API built with Spring Boot and MySQL.
- `Book-Store/`: The frontend user interface built with React and Vite.

## 🚀 Technologies Used

### Backend (`book_service`)
- **Java 21**
- **Spring Boot** (Web, Data JPA)
- **MySQL** (Database)
- **Hibernate** (ORM)
- **Maven**

### Frontend (`Book-Store`)
- **React 19**
- **Vite**
- **React Router**
- **React PDF**

## ⚙️ Setup Instructions

### 1. Database Setup
1. Ensure you have MySQL installed and running on `localhost:3306`.
2. Create a database named `student_tracker`.
3. The default user configured in `application.properties` is `springstudent` with the password `springstudent`. Update these in `book_service/src/main/resources/application.properties` if your local setup differs.

### 2. Running the Backend
1. Open your terminal and navigate to the `book_service` directory:
   ```bash
   cd book_service
   ```
2. Run the application using the Maven wrapper:
   ```bash
   ./mvnw spring-boot:run
   ```
   *The backend will typically run on `http://localhost:8080`.*

### 3. Running the Frontend
1. Open a new terminal window and navigate to the `Book-Store` directory:
   ```bash
   cd Book-Store
   ```
2. Install the necessary Node.js dependencies:
   ```bash
   npm install
   ```
3. Start the development server:
   ```bash
   npm run dev
   ```
   *The Vite frontend will start and provide a local URL (e.g., `http://localhost:5173`).*

## 📝 License
This project is open-source and available under the standard MIT License.
