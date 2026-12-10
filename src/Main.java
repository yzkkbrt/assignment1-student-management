import java.util.Locale;

/** Runs the student management demonstration and array analyses. */
public class Main {
    /** Starts the demonstration program. */
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Student[] students = {
            new Student("Aruzhan Sadyk", "S001", "Computer Science"),
            new Student("Dias Nur", "S002", "Information Systems"),
            new Student("Mira Askar", "S003", "Computer Science"),
            new Student("Arman Bek", "S004", "Data Science"),
            new Student("Dana Omar", "S005", "Information Systems")
        };

        students[0].updateGPA(3.80);
        students[0].addCredits(54);
        students[1].updateGPA(3.20);
        students[1].addCredits(48);
        students[2].updateGPA(3.60);
        students[2].addCredits(60);
        students[3].updateGPA(2.90);
        students[3].addCredits(36);
        students[4].updateGPA(3.95);
        students[4].addCredits(42);

        System.out.println("=== Student Management System ===");
        for (Student student : students) {
            System.out.println(student);
        }

        Course course = new Course(
                "Object-Oriented Programming", "Dr. Aigerim Sadykova", students.length);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\n=== Course Summary ===");
        System.out.println(course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent().getName());
        System.out.printf("Course average GPA: %.2f%n", course.courseAverageGPA());

        System.out.println("\n=== Student Array Analysis ===");
        System.out.println("Top GPA student: " + getTopStudent(students).getName());
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));

        demonstrateGpaValidation(students[0]);
    }

    /** @return the student with the highest GPA, or null when no students are present */
    public static Student getTopStudent(Student[] students) {
        validateArray(students);
        Student top = null;
        for (Student student : students) {
            if (student != null && (top == null || student.getGpa() > top.getGpa())) {
                top = student;
            }
        }
        return top;
    }

    /** @return the number of non-null students who meet the honors GPA threshold */
    public static int countHonors(Student[] students) {
        validateArray(students);
        int count = 0;
        for (Student student : students) {
            if (student != null && student.isHonors()) {
                count++;
            }
        }
        return count;
    }

    /** @return the sum of credits for all non-null students */
    public static int totalCredits(Student[] students) {
        validateArray(students);
        int total = 0;
        for (Student student : students) {
            if (student != null) {
                total += student.getCredits();
            }
        }
        return total;
    }

    /** Shows that invalid GPA input is rejected without stopping the program. */
    private static void demonstrateGpaValidation(Student student) {
        System.out.println("\n=== Validation Example ===");
        try {
            student.updateGPA(5.2);
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid GPA handled: " + exception.getMessage());
        }
    }

    /** Rejects a missing student array before an analysis begins. */
    private static void validateArray(Student[] students) {
        if (students == null) {
            throw new IllegalArgumentException("Student array cannot be null.");
        }
    }
}
