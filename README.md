# Student Record Management System

## 1. Project Overview

The Student Record Management System is a Java-based desktop application developed using Java Swing. It helps users manage student information efficiently through a graphical user interface.

The application supports adding, viewing, searching, updating, deleting, sorting, and filtering student records. It also provides average marks calculation and stores student information in a text file for future use.

This project demonstrates the practical implementation of Java Collections, Generics, Lambda Expressions, Streams API, Optional, File Handling, and Exception Handling.

## 2. Features

- Add new student records.
- View all student details.
- Search students using Student ID.
- Update existing student information.
- Delete student records.
- Sort students alphabetically by name.
- Sort students based on marks.
- Filter students by department.
- Calculate average marks.
- Save student records into a text file.
- Load saved records when the application starts.
- Validate student input and handle errors.

## 3. Technologies Used

- **Programming Language:** Java
- **Java Version:** Java 21
- **GUI:** Java Swing
- **IDE:** Visual Studio Code
- **Data Storage:** Text File
- **Development Platform:** Windows

## 4. Java Concepts Implemented

| Java Concept | Implementation |
|---|---|
| List | ArrayList to store student records |
| Set | HashSet to maintain unique student IDs |
| Map | HashMap to group students by department |
| Generics | Generic DataManager<T> class |
| Comparator | Sorting students by name and marks |
| Lambda Expressions | Used in collection operations |
| Streams API | Filtering, sorting and calculating average marks |
| Optional | Handling student search results |
| File Handling | Reading and writing student records |
| Exception Handling | Handling invalid inputs and errors |
| Java Swing | Building the graphical user interface |

## 5. Project Structure

```text
StudentRecordManagement/
│
├── src/
│   ├── model/
│   │   └── Student.java
│   │
│   ├── service/
│   │   └── StudentService.java
│   │
│   ├── generic/
│   │   └── DataManager.java
│   │
│   ├── file/
│   │   └── FileHandler.java
│   │
│   ├── exception/
│   │   └── InvalidStudentException.java
│   │
│   ├── gui/
│   │   └── MainFrame.java
│   │
│   └── Main.java
│
├── data/
│   └── students.txt
│
├── README.md
└── .gitignore
```

## 6. System Modules

### Student Module
Manages student information such as Student ID, Name, Department, Year, and Marks.

### Student Service Module
Handles student operations including adding, searching, updating, deleting, sorting, and filtering records.

### Generic Data Manager Module
Uses Java Generics to provide reusable methods for storing, retrieving, searching, and removing data.

### File Handling Module
Stores student records in a text file and retrieves them when the application is reopened.

### Exception Handling Module
Validates student details and handles invalid inputs, duplicate IDs, and other errors.

### GUI Module
Provides an interactive Java Swing interface for performing student management operations.

## 7. Requirements

- Java Development Kit (JDK 21 or later)
- Visual Studio Code
- Windows Operating System

## 8. How to Run the Project

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Open the Project Folder

Open the project folder in Visual Studio Code.

### Step 3: Compile the Application

Open the terminal and execute:

```powershell
javac -d out -sourcepath src src\Main.java
```

### Step 4: Run the Application

```powershell
java -cp out Main
```

The Student Record Management System window will open.

## 9. Sample Student Records

| Student ID | Name | Department | Year | Marks |
|---|---|---|---|---|
| 101 | Arun | MCA | 2 | 85.5 |
| 102 | Priya | BCA | 1 | 92 |
| 103 | Kumar | MCA | 2 | 78.5 |
| 104 | Divya | BSc CS | 3 | 95 |
| 105 | Rahul | BCA | 1 | 68 |

## 10. Testing

The application was tested with the following operations:

- Adding new student records.
- Searching using Student ID.
- Updating student details.
- Deleting student records.
- Sorting students by name and marks.
- Filtering students by department.
- Calculating average marks.
- Saving and loading records.
- Checking duplicate Student IDs.
- Validating empty names, invalid years, and marks outside the permitted range.

## 11. Advantages

- Simple and user-friendly graphical interface.
- Efficient student record management.
- Prevents duplicate student IDs.
- Supports sorting and filtering.
- Maintains records using file storage.
- Demonstrates important Java programming concepts.

## 12. Future Enhancements

- Database integration using MySQL.
- User authentication and login.
- Export student reports to PDF or Excel.
- Advanced student performance analysis.
- Improved dashboard and reporting features.

## 13. Conclusion

The Student Record Management System provides a simple and efficient way to manage student information using Java. The project demonstrates the practical application of Collections, Generics, Streams, Lambda Expressions, Optional, File Processing, and Exception Handling.

Developing this application helped in understanding object-oriented programming and the implementation of Java concepts in a real-world desktop application.

---

**Project:** Student Record Management System  
**Language:** Java  
**GUI:** Java Swing  
**Storage:** Text File