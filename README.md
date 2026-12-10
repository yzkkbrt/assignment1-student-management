# Assignment 1: Object-Oriented Student Management System

**Student:** Ayana Torebekkyzy  
**Group:** BDA 2603

## Project Overview

This Java console application stores student records and summarizes course and class data. It demonstrates classes and objects, constructors, encapsulation, validation through setters, arrays of objects, loops, conditionals, static methods, and composition: a `Course` keeps references to its enrolled `Student` objects.

## Class Descriptions

### `Student`

`Student` stores a student's name, ID, major, GPA, and earned credits as private fields. Its constructor accepts name, ID, and major, and initializes GPA and credits to zero. Getters and setters provide controlled access. GPA is restricted to 0.0-4.0; text fields cannot be blank; credits cannot be negative. `addCredits` increases earned credits, `updateGPA` changes GPA, `isHonors` checks for a GPA of at least 3.5, and `toString` formats the record.

### `Course`

`Course` stores its name, instructor, and a fixed-size `Student[]`. `addStudent` checks the index and student value. `courseAverageGPA` ignores empty positions, and `highestCreditStudent` returns the enrolled student with the most credits (or `null` if no students are enrolled). `getStudents` returns a copy of the array.

### `Main`

The driver creates five students, assigns GPAs and credits, prints each record, adds students to a course, and displays the course average and highest-credit student. Three static methods analyze the array: `getTopStudent`, `countHonors`, and `totalCredits`.

## Compile and Run

From the repository root, use JDK 8 or newer:

```bash
cd src
javac *.java
java Main
```

The program is console-based and has no external dependencies.

## Sample Results

The demonstration data produces a course average GPA of **3.49**, identifies **Mira Askar** as the student with the most credits, identifies **Dana Omar** as the top GPA student, counts **3** honors students, and reports **240** total credits.

## Reflection

Работая над проектом, я научилась распределять задачи между классами и использовать массив объектов для хранения студентов. Ещё я попрактиковалась в циклах и отдельных методах для расчёта среднего GPA, поиска студентки с наибольшим количеством кредитов и анализа массива студентов.

Сложнее всего было учесть пустые ячейки массива и не допустить некорректные значения GPA, кредитов и индексов. Проверки помогли избежать неверных результатов. Инкапсуляция оказалась полезной: приватные поля нельзя случайно изменить напрямую, а геттеры и сеттеры позволяют контролировать изменения данных.

## Repository Structure

```text
assignment1-student-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── README.md
└── .gitignore
```

## Git Workflow

The project is maintained in GitHub with focused commits for the `Student` class, course logic, and demonstration program. The README documents the project, design, and steps to compile and run it.


## Program Output Screenshot

The screenshot below demonstrates the output of the program.

![Console output showing student records, course summary, and array analysis](docs/screenshots/program-output.png)
