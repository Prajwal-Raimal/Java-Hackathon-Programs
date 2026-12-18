# ☕ Java Hackathon Programs – Round 2

A collection of Java programming solutions developed as part of **The Kiran Academy – Hackathon Round 2 (Question Bank Set 2)**.

This repository contains 8 Java programming problems divided into two sections: Analytical Programs and Logical Program Coding. These programs demonstrate practical implementation of Object-Oriented Programming (OOP), Java Collections Framework, arrays, strings, and problem-solving techniques.

The main objective of this repository is to strengthen Java programming fundamentals, improve logical thinking, and develop coding skills for technical interviews and programming competitions.

---

## 📌 Table of Contents

- [About the Project](#-about-the-project)
- [Objectives](#-objectives)
- [Problem Categories](#-problem-categories)
- [Section 1: Analytical Programs](#-section-1-analytical-programs)
  - [Problem 1: Employee Bonus Management](#1-employee-bonus-management)
  - [Problem 2: Hospital Patient Management](#2-hospital-patient-management)
  - [Problem 3: Food Delivery System](#3-food-delivery-system)
  - [Problem 4: Student Course Registration System](#4-student-course-registration-system)
- [Section 2: Logical Program Coding](#-section-2-logical-program-coding)
  - [Program 1: Number Pattern Generation](#1-number-pattern-generation)
  - [Program 2: First Non-Repeating Element](#2-first-non-repeating-element-in-an-array)
  - [Program 3: Largest and Smallest Numbers in a String](#3-largest-and-smallest-numbers-in-a-string)
  - [Program 4: Maximum Frequency Character](#4-maximum-frequency-character-in-a-string)
- [Technologies Used](#-technologies-used)
- [Project Structure](#-project-structure)
- [How to Run the Programs](#-how-to-run-the-programs)
- [Java Concepts Practiced](#-java-concepts-practiced)
- [Learning Outcomes](#-learning-outcomes)
- [Author](#-author)

---

## 📖 About the Project

The Java Hackathon Programs repository contains solutions to programming questions provided in The Kiran Academy Hackathon Round 2.

The question bank consists of two major sections:

**1. Analytical Programs**

This section focuses on implementing real-world application scenarios using Java Object-Oriented Programming concepts and Java Collections.

**2. Logical Program Coding**

This section focuses on developing logical thinking and solving programming problems involving patterns, arrays, strings, and character frequency.

All programs are implemented using Java with suitable dummy data. No external database is required.

---

## 🎯 Objectives

The main objectives of this project are:

- Strengthen Core Java programming fundamentals.
- Understand and implement Object-Oriented Programming concepts.
- Practice inheritance, abstraction, interfaces, and method overriding.
- Understand and use the Java Collections Framework.
- Perform CRUD operations using Java Collections.
- Improve array and string manipulation skills.
- Develop logical thinking and problem-solving abilities.
- Gain practical experience in writing and organizing Java programs.
- Prepare for technical interviews and coding rounds.

---

## 📚 Problem Categories

| Section | Category | Total Problems |
|---|---|---:|
| Section 1 | Analytical Programs | 4 |
| Section 2 | Logical Program Coding | 4 |
| **Total** | | **8** |

---

# 🔹 Section 1: Analytical Programs

This section contains four analytical programming problems based on real-world application scenarios.

## 1. Employee Bonus Management

**Problem Description:**

Create an Employee class with employee details such as employee ID, employee name, and basic salary.

Create a Manager subclass that inherits from Employee and contains an additional department attribute.

Implement a `calculateBonus()` method in the Employee class and override it in the Manager class to calculate bonuses using a different percentage.

**Key Features:**
- Employee class with common attributes.
- Manager class using inheritance.
- Bonus calculation using method overriding.
- Display employee and manager details.
- Calculate bonuses using different percentages.

**Java Concepts Used:**
- Classes and Objects
- Inheritance
- Method Overriding
- Encapsulation
- Runtime Polymorphism

**Objective:**

To understand how inheritance and method overriding allow different classes to implement their own versions of a common method.

---

## 2. Hospital Patient Management

**Problem Description:**

Develop a Hospital Patient Management System using Java interfaces and ArrayList.

Create a PatientOperations interface containing methods to add a patient, search for a patient by ID, display all patients, and remove a patient.

Implement the interface in a Hospital class and use ArrayList to store Patient objects.

**Key Features:**
- Add multiple patient records.
- Search patients using patient ID.
- Display all patient records.
- Remove a patient from the collection.
- Store patient information using ArrayList.

**Patient Attributes:**
- patientId
- patientName
- age
- disease

**Java Concepts Used:**
- Interfaces
- Classes and Objects
- ArrayList
- CRUD Operations
- Encapsulation
- Enhanced For Loop

**Objective:**

To understand interface implementation and perform basic CRUD operations using Java Collections.

---

## 3. Food Delivery System

**Problem Description:**

Design a Food Delivery System using an abstract class and multiple interfaces.

Create an abstract class named FoodOrder containing common attributes such as order ID, customer name, and order amount.

Declare abstract methods to calculate delivery charges and display order details.

Create Payment and OrderTracking interfaces to handle payment processing and order tracking.

Implement the required functionality in HomeDeliveryOrder and PickupOrder classes.

**Key Features:**
- Manage food order information.
- Calculate delivery charges.
- Process payment.
- Track order status.
- Support home delivery and pickup orders.

**Java Concepts Used:**
- Abstract Classes
- Abstraction
- Interfaces
- Inheritance
- Method Overriding
- Multiple Inheritance Through Interfaces

**Objective:**

To understand abstraction and interfaces by implementing multiple functionalities in a real-world food delivery scenario.

---

## 4. Student Course Registration System

**Problem Description:**

Create a Course Registration System using the Java Collections Framework.

Create a Course class containing course ID, course name, duration, and fees.

Use a suitable Collection to perform operations such as adding, updating, removing, and searching courses.

Display courses according to duration, search courses by name, and filter courses whose fees fall within a specified range.

**Key Features:**
- Add new courses.
- Update existing course information.
- Remove courses.
- Search courses by name.
- Sort courses by duration.
- Display courses within a given fee range.

**Course Attributes:**
- courseId
- courseName
- duration
- fees

**Java Concepts Used:**
- Java Collections Framework
- ArrayList
- Comparator
- Sorting
- Searching
- Filtering
- Lambda Expressions

**Objective:**

To understand how Java Collections simplify data management, searching, sorting, updating, and filtering operations.

---

# 🔹 Section 2: Logical Program Coding

This section contains four logical programming problems focused on arrays, strings, patterns, and problem-solving.

## 1. Number Pattern Generation

**Problem Description:**

Generate the following number pattern using Java loops.

**Expected Output:**

    1
    2 4
    3 6 9
    4 8 12 16
    5 10 15 20 25

**Key Features:**
- Generate a multiplication-based number pattern.
- Use nested loops.
- Print numbers in the required format.

**Java Concepts Used:**
- Nested For Loops
- Conditional Logic
- Number Patterns
- Basic Mathematical Operations

**Objective:**

To improve understanding of nested loops and logical pattern generation.

---

## 2. First Non-Repeating Element in an Array

**Problem Description:**

Find the first element in an array that appears only once.

**Input:**

    [10, 20, 10, 30, 40, 20, 50, 30]

**Expected Output:**

    40

**Key Features:**
- Traverse array elements.
- Identify duplicate elements.
- Find the first element with frequency one.
- Handle arrays containing duplicate values.

**Java Concepts Used:**
- Arrays
- Loops
- Frequency Counting
- Conditional Statements

**Objective:**

To develop logical thinking and understand how to identify unique elements in an array.

---

## 3. Largest and Smallest Numbers in a String

**Problem Description:**

Find the largest and smallest numbers present in a given string.

**Input:**

    "Room 204, Block 17, Floor 6"

**Expected Output:**

    Largest number = 204
    Smallest number = 6

**Key Features:**
- Extract numeric values from a string.
- Identify the largest number.
- Identify the smallest number.
- Compare extracted numbers.

**Java Concepts Used:**
- String Handling
- Character Checking
- Number Extraction
- Loops
- Mathematical Comparisons

**Objective:**

To understand string traversal and numeric data extraction.

---

## 4. Maximum Frequency Character in a String

**Problem Description:**

Find the character that occurs the maximum number of times in a given string.

**Input:**

    "programming"

**Expected Output:**

    Maximum frequency character = g
    Frequency = 2

**Key Features:**
- Traverse string characters.
- Count character occurrences.
- Identify the maximum frequency.
- Display the character and its frequency.

**Java Concepts Used:**
- Strings
- Character Handling
- Frequency Counting
- Arrays or Collections
- Loops

**Objective:**

To understand character frequency calculation and string manipulation techniques.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Programming Language |
| Core Java | Fundamental programming concepts |
| OOP | Object-oriented application design |
| Java Collections | Data storage and management |
| ArrayList | Store and manage objects |
| Git | Version Control |
| GitHub | Source Code Hosting |

---

## 📁 Project Structure

The repository is organized into two main sections to make the programs easy to understand, navigate, and execute.

    Java-Hackathon-Programs/
    │
    ├── README.md
    │
    ├── Analytical-Programs/
    │   │
    │   ├── Problem1-EmployeeBonus/
    │   ├── Problem2-HospitalManagement/
    │   ├── Problem3-FoodDelivery/
    │   └── Problem4-CourseRegistration/
    │
    └── Logical-Programs/
        │
        ├── Program1-NumberPattern/
        ├── Program2-FirstNonRepeating/
        ├── Program3-LargestSmallestNumber/
        └── Program4-MaximumFrequencyCharacter/

---

## ▶️ How to Run the Programs

Follow these steps to execute the programs on your local machine.

**Prerequisites:**

- Java Development Kit (JDK) installed.
- Any Java IDE such as Eclipse, IntelliJ IDEA, or Spring Tool Suite.
- Basic knowledge of Java programming.

**Step 1: Clone the Repository**

    git clone https://github.com/YOUR-USERNAME/Java-Hackathon-Programs.git

**Step 2: Navigate to the Project Folder**

    cd Java-Hackathon-Programs

**Step 3: Open the Required Program**

Navigate to the folder of the problem you want to execute.

**Step 4: Compile the Java Program**

    javac FileName.java

**Step 5: Run the Java Program**

    java ClassName

Note: Replace `FileName` and `ClassName` with the actual Java source filename and class name. For programs containing multiple Java files, compile all required files together or run them through your IDE.

---

## 🧠 Java Concepts Practiced

The following Java concepts are covered throughout this repository.

### Object-Oriented Programming

- Classes and Objects
- Inheritance
- Abstraction
- Interfaces
- Method Overriding
- Encapsulation
- Polymorphism

### Java Collections Framework

- ArrayList
- Adding and Removing Elements
- Searching and Updating Records
- Sorting Collections
- Comparator
- Filtering Records

### Logical Programming

- Arrays
- String Manipulation
- Character Handling
- Nested Loops
- Frequency Counting
- Number Patterns
- Mathematical Operations
- Conditional Statements

---

## 📈 Learning Outcomes

By completing these programming problems, I gained practical experience in:

1. Applying Object-Oriented Programming concepts in real-world scenarios.
2. Designing applications using abstract classes and interfaces.
3. Implementing inheritance and method overriding.
4. Managing data using Java Collections.
5. Performing CRUD operations without using a database.
6. Implementing searching, sorting, and filtering techniques.
7. Solving array and string-based coding problems.
8. Improving logical thinking and programming skills.
9. Writing structured and reusable Java code.
10. Preparing for technical interviews and coding assessments.

---

## 🚀 Future Improvements

Possible improvements for this repository include:

- Improving input handling and validation.
- Adding exception handling.
- Optimizing searching and sorting logic.
- Adding more Java coding challenges.
- Including time and space complexity analysis.
- Adding unit tests for important operations.

---

## 👨‍💻 Author

**Java Developer | MCA Student**

This repository represents my practice and learning journey in Java programming, Object-Oriented Programming, Collections, and logical problem-solving.

I created these solutions to strengthen my Core Java knowledge and prepare for technical interviews and real-world software development.

---

⭐ If you find this repository helpful, consider giving it a star!

**Thank you for visiting my repository!**
