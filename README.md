# 📊 Student Grade Management System

A console-based Student Grade Management System built in Java, demonstrating core Object-Oriented Programming, Java Collections Framework, Stream API, and Lambda Expressions.

## 📋 Features

- **Add students** with auto-generated IDs (S001, S002 ...)
- **Record grades** per subject with input validation (0–100)
- **Auto letter grading** — A, B, C, D, F based on average
- **Class report** with all student averages and grades
- **Subject-wise averages** across all students
- **Top-N leaderboard** — ranked by performance
- **Search student** by ID with subject-wise grade breakdown
- Custom **exception handling** for invalid inputs

## 🛠️ Tech Stack

- **Language:** Java (JDK 8+)
- **Concepts:** OOP, Collections (HashMap, LinkedHashMap), Stream API, Lambda Expressions, Optional, Exception Handling

## 🏗️ Project Structure

```
StudentGradeManager/
└── src/
    ├── Student.java        # Holds student data — ID, name, grades (LinkedHashMap)
    ├── GradeManager.java   # Business logic — analytics, search, report generation
    └── Main.java           # Entry point — CLI menu and user interaction
```

## ⚙️ Design Overview

```
Student
├── id, name
├── grades: LinkedHashMap<String, Double>    → ordered subject-grade pairs
├── getAverage()       → Stream API
└── getLetterGrade()   → A/B/C/D/F logic

GradeManager
├── students: HashMap<String, Student>       → O(1) lookup by ID
├── addStudent()       → auto ID generation
├── addGrade()         → delegates to Student with validation
├── findById()         → returns Optional<Student>
├── getTopPerformers() → Stream + Comparator + limit
├── getSubjectAverages()  → Stream grouping & averaging
└── printReport()      → full class report
```

## 🚀 How to Run

**Prerequisites:** Java JDK 8 or above

```bash
cd src
javac *.java
java Main
```

## 🖥️ Menu Options

```
1. Add Student
2. Add Grade
3. View Report
4. Search Student
5. Exit
```

## 💡 Sample Output

```
========== STUDENT GRADE REPORT ==========
ID: S001 | Name: Alice Johnson        | Avg: 88.33 | Grade: B
ID: S002 | Name: Bob Smith            | Avg: 71.67 | Grade: C
ID: S003 | Name: Carol White          | Avg: 94.33 | Grade: A
ID: S004 | Name: David Lee            | Avg: 61.00 | Grade: D
ID: S005 | Name: Eva Martinez         | Avg: 83.33 | Grade: B

--- Subject Averages ---
  Math           : 79.60
  Science        : 79.00
  English        : 80.60

--- Top 3 Performers ---
  ID: S003 | Name: Carol White   | Avg: 94.33 | Grade: A
  ID: S001 | Name: Alice Johnson | Avg: 88.33 | Grade: B
  ID: S005 | Name: Eva Martinez  | Avg: 83.33 | Grade: B
==========================================
```

## 🔑 Key Concepts Demonstrated

| Concept | Implementation |
|---|---|
| OOP | Student and GradeManager separation of concerns |
| HashMap | O(1) student lookup by auto-generated ID |
| LinkedHashMap | Preserves insertion order of subject grades |
| Stream API | Averages, sorting, filtering — no manual loops |
| Lambda Expressions | Used throughout for clean, concise logic |
| Optional | Null-safe student search via `findById()` |
| Comparator | `comparingDouble().reversed()` for leaderboard |
| Exception Handling | Grade range validation, student not found errors |

## 👨‍💻 Author

**Mohammad Kaif**
[LinkedIn](https://linkedin.com/in/mohammad--kaif) · [GitHub](https://github.com/mohmmadkaif7)