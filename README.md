# Assignment 1: Object-Oriented Student Management System

**Student:** Ayana Torebekkyzy  
**Group:** BDA 2603

## Project Overview

This Java console application stores student records and summarizes course and class data. It demonstrates classes and objects, constructors, encapsulation, validation through setters, arrays of objects, loops, conditionals, static methods, and composition. A `Course` has an array of enrolled `Student` objects and uses those objects to calculate course information.

## Class Descriptions

### `Student`

`Student` stores a student's name, ID, major, GPA, and earned credits as private fields. Its constructor accepts a name, ID, and major, then initializes GPA and credits to zero. Getters and setters provide controlled access. GPA must be from 0.0 to 4.0, text fields cannot be blank, and credits cannot be negative. `addCredits` increases earned credits, `updateGPA` changes GPA, `isHonors` checks for a GPA of at least 3.5, and `toString` formats the record.

### `Course`

`Course` stores its name, instructor, and a fixed-size `Student[]` array. This is the composition (has-a) relationship in the project: a course contains references to the students enrolled in it and uses them for calculations. `addStudent` checks the index and student value. `courseAverageGPA` skips empty positions, while `highestCreditStudent` returns the enrolled student with the most credits or `null` when the course is empty. `getStudents` returns a copy of the array.

### `Main`

The driver creates five students, assigns their GPAs and credits, prints each record, adds the students to a course, and displays the course average and highest-credit student. Three static methods analyze the student array: `getTopStudent`, `countHonors`, and `totalCredits`. A short validation example also demonstrates how an invalid GPA is caught and reported without stopping the program.

## Compile and Run

From the repository root, use JDK 8 or newer:

```bash
cd src
javac *.java
java Main
```

The program is console-based and needs no external libraries.

## Sample Output

```text
=== Student Management System ===
Student{name='Aruzhan Sadyk', id='S001', major='Computer Science', gpa=3.80, credits=54, honors=true}
Student{name='Dias Nur', id='S002', major='Information Systems', gpa=3.20, credits=48, honors=false}
Student{name='Mira Askar', id='S003', major='Computer Science', gpa=3.60, credits=60, honors=true}
Student{name='Arman Bek', id='S004', major='Data Science', gpa=2.90, credits=36, honors=false}
Student{name='Dana Omar', id='S005', major='Information Systems', gpa=3.95, credits=42, honors=true}

=== Course Summary ===
Course{name='Object-Oriented Programming', instructor='Dr. Aigerim Sadykova', enrolled=5/5, averageGPA=3.49}
Highest-credit student: Mira Askar
Course average GPA: 3.49

=== Student Array Analysis ===
Top GPA student: Dana Omar
Honors students: 3
Total credits: 240

=== Validation Example ===
Invalid GPA handled: GPA must be between 0.0 and 4.0.
```

## Program Output Screenshot

The screenshot below shows the console output produced by the program.

![Console output showing student records, course summary, and validation handling](docs/screenshots/program-output.png)

## Reflection

Работая над проектом, я научилась распределять задачи между классами и использовать массив объектов для хранения студентов. Я попрактиковалась в циклах и отдельных методах для расчёта среднего GPA, поиска студентки с наибольшим количеством кредитов и анализа массива студентов.

Сложнее всего было правильно обрабатывать пустые ячейки массива и не допускать некорректные значения GPA, кредитов и индексов. Проверки помогли избежать неверных результатов. Инкапсуляция оказалась полезной: приватные поля нельзя случайно изменить напрямую, а геттеры и сеттеры позволяют контролировать изменение данных.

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

The repository uses focused commits for separate implementation and documentation changes. New commit messages follow the format `type(scope): short description`, for example `docs(readme): explain composition and run steps`. The `v1.0` tag marks the finished assignment release.
