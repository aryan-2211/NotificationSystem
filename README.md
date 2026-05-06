# 📬 Notification System (LLD Project)

## 🚀 Overview

This project implements a **Notification System** using core Low-Level Design (LLD) principles in Java.

The system supports sending notifications via multiple channels such as:
- Email
- SMS
- Push Notifications

It is designed to be:
- **Extensible** (easy to add new channels)
- **Loosely coupled**
- **Testable**

---

## 🧠 Design Principles Used

### Interface-based Design
- Notification → defines contract for sending notifications  
- Logger → defines contract for logging  

### Dependency Injection (Constructor Injection)
Dependencies are injected into NotificationService.

### Composition over Inheritance
- NotificationService has Notification  
- NotificationService has Logger  

### Open/Closed Principle
New notification types can be added without modifying existing code.

---

## 📁 Project Structure

src/
 ├── logger/
 ├── model/
 ├── notification/
 ├── service/
 └── Main.java

---

## ⚙️ How It Works

Main → Create model → Inject dependencies → Process  
Service → send() → log()

---

## ▶️ How to Run

Compile:
find src -name "*.java" > sources.txt
javac -d out @sources.txt Main.java

Run:
java -cp out Main

---

## 🎯 Key Takeaways

- Interfaces enable flexibility  
- DI reduces coupling  
- Clean design improves maintainability  

---

## 👨‍💻 Author

Aryan Shandilya
