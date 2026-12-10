# Assignment 1: Object-Oriented Student Management System

**Student:** Ayana Torebekkyzy  
**Group:** BDA 2603

## Project Overview

This Java console application stores student records and summarizes course and class data. It demonstrates classes and objects, constructors, encapsulation, validation through setters, arrays of objects, loops, conditionals, static methods, and composition: a `Course` keeps references to its enrolled `Student` objects.

## Class Descriptions

### `Student`

`Student` stores a student's name, ID, major, GPA, and earned credits as private fields. Its constructor accepts name, ID, and major, and initializes GPA and credits to zero. Getters and setters provide controlled access. GPA is restricted to 0.0-4.0; text fields cannot be blank; credits cannot be negative. `addCredits` increases earned credits, `updateGPA` changes GPA, `isHonors` checks for a GPA of at least 3.5, and `toString` formats the record.

### `Course`

`Course` stores a course name, instructor name, and fixed-size `Student[]` array. `addStudent` checks the index and student value. `courseAverageGPA` ignores empty positions, while `highestCreditStudent` returns the enrolled student with the most credits (or `null` when the course is empty). `getStudents` returns a copy of the array.

### `Main`

The program creates five students, assigns their GPAs and credits, prints each record, adds students to a course, and displays the course GPA average and the student with the most credits. Three static methods analyze the student array: `getTopStudent`, `countHonors`, and `totalCredits`.

## Compile and Run

From the repository root, use JDK 8 or newer:

```bash
cd src
javac *.java
java Main
```

The program is console-based and has no external dependencies.

## Sample Results

For the included demonstration data, the course GPA average is 3.49. Mira Askar has the most credits, Dana Omar has the highest GPA, three students meet the honors threshold, and the students have 240 credits in total.

## Reflection

Работая над проектом, я научилась распределять задачи между классами и хранить студентов в массиве объектов. Я попрактиковалась в использовании циклов и отдельных методов для вычисления среднего балла, поиска студентки с наибольшим количеством кредитов и анализа массива студентов.

Сложнее всего мне было правильно обрабатывать пустые ячейки массива и не допускать некорректные значения GPA, количества кредитов и индексов. Проверки помогли избежать неверных результатов. Я также лучше поняла пользу инкапсуляции: закрытые поля нельзя случайно изменить напрямую, а геттеры и сеттеры позволяют контролировать изменение данных.

## Repository Structure

```text
assignment1-student-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   └── screenshots/
│       └── program-output.png
├── README.md
└── .gitignore
```

## Git Workflow

The project is maintained in GitHub with separate commits for the student class, course logic, demo program, and documentation. This README describes the project structure and how to compile and run the program.

## Program Output Screenshot

The screenshot below shows the program output.

![Console output showing student records, course summary, and array analysis](docs/screenshots/program-output.png)
