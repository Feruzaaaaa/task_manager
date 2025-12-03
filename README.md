# Task Manager (Spring Boot)

This project is a simple REST API application for managing tasks, built with **Spring Boot**. You can create, retrieve, update, and delete tasks.

---

## 🚀 Features

The application supports the following operations:

### ✔ 1. Create a Task

**POST** `/tasks`

Example Body (JSON):

```json
{
  "title": "Learn Spring Boot",
  "description": "Finish problem set 01",
  "completed": false
}
```

### ✔ 2. Get All Tasks

**GET** `/tasks`

No body required.

### ✔ 3. Get a Task by ID

**GET** `/tasks/{id}`

Example:

```
GET /tasks/1
```

### ✔ 4. Update a Task

**PUT** `/tasks/{id}`

Example Body:

```json
{
  "title": "Updated task",
  "description": "New description",
  "completed": true
}
```

### ✔ 5. Delete a Task

**DELETE** `/tasks/{id}`

Example:

```
DELETE /tasks/1
```

No body required.

---

## 🛠 Technologies Used

* Java 17
* Spring Boot 4.0
* Spring Web MVC
* Lombok

---

## ▶ How to Run the Project

1. Open the project in **IntelliJ IDEA**.
2. Run the main class:

```
TaskManagerApplication
```

3. The server will start at:

```
http://localhost:8080
```

---

## 🧪 Testing the API in Postman

### 1. Choose the method (POST / GET / PUT / DELETE)

### 2. Enter the URL

### 3. Add JSON Body if required

### 4. Click **Send**

Example URLs:

```
POST    http://localhost:8080/tasks
GET     http://localhost:8080/tasks
GET     http://localhost:8080/tasks/1
PUT     http://localhost:8080/tasks/1
DELETE  http://localhost:8080/tasks/1
```

---

## 📌 Project Structure

```
src/main/java/com/example/taskmanager/
│
├─ controller/   → REST controllers
├─ service/      → Business logic
├─ repository/   → In-memory data storage
├─ model/        → Task model
└─ TaskManagerApplication.java → Application entry point
```

---

## 💛 Author

This project was created by **Feruza Atamtaeva** as part of Task Manager project.

<img width="1259" height="861" alt="image" src="https://github.com/user-attachments/assets/0b45d367-267e-4685-bc3b-a9c2a90e6cb8" />

