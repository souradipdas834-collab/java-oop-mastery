# ☕ Java OOP Mastery & Pure-Java API Mock Engine

A structured, hands-on 14-day journey mastering Object-Oriented Programming (OOP) principles, SOLID architecture, and clean backend design in pure Java. Each daily module progressively builds toward a modular **v1.0 Pure-Java API Mock Engine**.

---

## 🎯 Core Objectives
* **Deep OOP Foundations:** Master classes, heap memory references, constructors, `static`, inheritance, polymorphism, and encapsulation without relying on frameworks.
* **Interface-Driven Design:** Apply **Composition over Inheritance** and **Dependency Inversion** to build decoupled, swappable system components.
* **Production Readiness:** Implement generic type safety (`<T>`), custom exception handling, and SOLID design principles before transitioning to Spring Boot.

---

## 🗺️ Progress Tracker & Daily Builds

### Foundations (OOP 1)
* [ ] **Day 0:** Classes, Objects, Heap References, Constructor Overloading (`this`), & `final` — *Build: `MockRoute` Blueprint*

### Week 1: Core Pillars & Polymorphism
* [ ] **Day 1:** Packages, `static`, & Singleton Pattern — *Build: Thread-Safe `Logger` Utility*
* [ ] **Day 2:** Inheritance & `super` — *Build: `HttpRequest` Hierarchy (`GetRequest`, `PostRequest`)*
* [ ] **Day 3:** Polymorphism & Dynamic Method Dispatch — *Build: Multi-Channel Notification Dispatcher*
* [ ] **Day 4:** Encapsulation & Access Modifiers — *Build: Encapsulated `ApiRateLimiter`*
* [ ] **Day 5:** Week 1 Consolidation — *Build: Console User & Role Management System*

### Week 2: Interfaces, Generics, & Architecture
* [ ] **Day 6:** Abstract Classes — *Build: `BaseExporter` (`JsonExporter`, `CsvExporter`)*
* [ ] **Day 7:** Interfaces & Contracts — *Build: `StorageEngine` Contract & `InMemoryStorage`*
* [ ] **Day 8:** Composition Over Inheritance — *Build: Decoupled `MockEngine` with Swappable `FileStorage`*
* [ ] **Day 9:** Generics & Type Safety — *Build: Generic `ApiResponse<T>` Wrapper*
* [ ] **Day 10:** Custom Exceptions — *Build: `RouteNotFoundException` Handling*
* [ ] **Day 11:** SOLID Principles (S & O) — *Build: Single-Responsibility Refactoring*
* [ ] **Day 12:** SOLID Principles (L, I, & D) — *Build: Segregated `ReadableStorage` / `WritableStorage` Contracts*
* [ ] **Day 13:** Open-Source Code Analysis — *Study: Jenkins Core Architecture (`hudson.model.Action`)*
* [ ] **Day 14:** **Final Capstone** — *Build: v1.0 Modular Pure-Java API Mock Engine*

---

## 📂 Repository Structure

```text
java-oop-mastery/
├── oop-00-foundations/       # MockRoute, constructor overloading, heap reference tests
├── oop-01-singleton-logger/  # Packages, static blocks, Singleton Logger
├── oop-02-inheritance/       # HttpRequest hierarchy
├── ...
└── capstone-mock-engine/     # Unified v1.0 Pure-Java API Mock Engine
    └── src/main/java/com/mockengine/
        ├── exceptions/       # Custom runtime exceptions
        ├── models/           # MockRoute, ApiResponse<T>
        ├── services/         # MockEngine routing logic
        ├── storage/          # StorageEngine interface & implementations
        └── utils/            # Singleton Logger
```

---

## 🚀 How to Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com
   cd java-oop-mastery
   ```

2. **Compile and run any daily module (example for Day 0):**
   ```bash
   cd oop-00-foundations
   javac Main.java MockRoute.java
   java Main
   ```

---

## 🛠️ Tech Stack
* **Language:** Java (JDK 17+)
* **Tools:** Git, GitHub, CLI / IntelliJ IDEA
*