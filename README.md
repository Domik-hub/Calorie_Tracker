# Calorie Tracker

A specialized backend service for tracking daily nutrition and physical activities. The system automatically calculates your calorie balance using the formula: `Consumed - Burned = Net`.

---

## 🚀 Features

* **Smart Activity Factory**: Uses the **Factory Method Pattern** to dynamically create Cardio or Strength activities.
* **Automated Calculations**: Logic is handled within the `DailyLog` entity to ensure real-time calorie balance.
* **RESTful Management**: Complete CRUD operations for meals and workouts.
* **Data Consistency**: Relational mapping between daily logs, meals, and activities using Hibernate.

---

## 📊 API Endpoints

### 🏃 Activity Tracker
| Method | Endpoint | Params | Description |
| :--- | :--- | :--- | :--- |
| `POST` | `/activity` | `type`, `name`, `burned` | Adds a workout (CARDIO/STRENGTH) |
| `DELETE` | `/activity/{id}` | `id` | Removes a workout by ID |

### 🥗 Meal Tracker
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/meal` | Register a new meal entry |
| `DELETE` | `/meal/{id}` | Remove a meal entry by ID |

### 📋 Statistics
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/all` | Get full history and current calorie balance |

---

## 🏗 Design Patterns

The project implements the **Factory Method Pattern** via `ActivityFactory`. This allows the application to remain decoupled from specific activity subclasses (`CardioActivity`, `StrengthActivity`).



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

## 💡 Example Usage (Postman)

**Request:** `POST http://localhost:8080/api/calories/today`
