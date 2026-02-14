# 🍎 Calorie Tracker REST API

A specialized backend service for tracking daily nutrition and physical activities. The system automatically calculates your calorie balance and includes an **In-Memory Caching Layer** for high performance.

---

## 🚀 Key Features

* **Smart Activity Factory**: Uses the **Factory Method Pattern** to dynamically create Cardio or Strength activities.
* **Performance Optimization**: Implements a custom **In-Memory Cache** (Singleton) to reduce database load for frequently accessed data.
* **Automated Calculations**: Real-time calorie balance logic (`Consumed - Burned = Net`).
* **RESTful Management**: Complete CRUD operations with automatic cache invalidation on data updates.

---

## 🏗 Design Patterns

The project demonstrates advanced object-oriented design by implementing multiple patterns:

### 1. Factory Method Pattern
Used in `ActivityFactory` to decouple the creation logic of `CardioActivity` and `StrengthActivity` from the main business logic.

### 2. Singleton Pattern (Bonus Task)
Used in `CalorieCache` to ensure only **one instance** of the cache exists throughout the application lifecycle. This class manages the storage and retrieval of frequently requested data.

---

## 📊 API Endpoints

### 🏃 Activity Tracker
| Method | Endpoint | Params | Description |
| :--- | :--- | :--- | :--- |
| `POST` | `/activity` | `type`, `name`, `burned` | Adds a workout (Invalidates Cache) |
| `DELETE` | `/activity/{id}` | `id` | Removes a workout (Invalidates Cache) |

### 🥗 Meal Tracker
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/meal` | Register a new meal entry |
| `DELETE` | `/meal/{id}` | Remove a meal entry |

### 📋 Statistics
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/all` | Get full history (Served from **Cache** if available) |

---

## ⚙️ Setup & Installation

1.  **Database Configuration** (`src/main/resources/application.properties`):
    ```properties
    spring.datasource.url=jdbc:postgresql://localhost:5432/calorie_db
    spring.datasource.username=postgres
    spring.datasource.password=your_password
    ```

2.  **Build & Run**:
    ```bash
    mvn clean install
    mvn spring-boot:run
    ```

---

## 💡 Caching Logic (Bonus)

The application uses a `ConcurrentHashMap` based cache to store the result of `getAllLogs()`.
* **Read Operation**: Checks cache first. If empty, queries DB and updates cache.
* **Write/Delete Operation**: Automatically clears the cache to ensure data consistency.