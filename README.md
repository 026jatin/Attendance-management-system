# 📌 Attendance Management System

A **Spring Boot Attendance Management System** built with **Java 21** and **Spring Boot 3.5.5**.  
It provides REST APIs to **mark attendance (Punch In/Out)** and **fetch attendance summaries** for a given time range.

---

## 🚀 Features
- Employees can **Punch In** and **Punch Out** multiple times per day.
- Punches must **alternate** (`IN → OUT → IN → OUT …`).
- APIs to fetch **attendance summary**:
    - Daily breakdown of records.
    - Work hours per day.
    - Total work hours for entire duration.
- Handles **missing punch-outs** (auto-calculated using query end-time).
- **Exception Handling** with `@ControllerAdvice`.
- Uses **ResponseEntity** for clean REST responses.
- **In-memory H2 database**
- Includes **Postman Collection** for quick testing.

---

## 🛠️ Tech Stack
- **Java 21**
- **Spring Boot 3.5.5**
- **Spring Web**
- **Spring Data JPA**
- **H2 Database** (default)
- **Lombok**
- **Postman** (API testing)

---

## ⚙️ Deployment Steps

### 1️⃣ Clone the Repository
```sh
git clone https://github.com/026jatin/Attendance-management-system.git
cd attendance-management
