import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Student[] students = {
            new Student("Aruzhan Sadyk", "S001", "Computer Science"),
            new Student("Dias Nur", "S002", "Information Systems"),
            new Student("Mira Askar", "S003", "Computer Science"),
            new Student("Arman Bek", "S004", "Data Science"),
            new Student("Dana Omar", "S005", "Information Systems")
        };

        students[0].updateGPA(3.80); students[0].addCredits(54);
        students[1].updateGPA(3.20); students[1].addCredits(48);
        students[2].updateGPA(3.60); students[2].addCredits(60);
        students[3].updateGPA(2.90); students[3].addCredits(36);
        students[4].updateGPA(3.95); students[4].addCredits(42);

        System.out.println("=== Student Management System ===");
        for (Student student : students) System.out.println(student);

        Course course = new Course("Object-Oriented Programming", "Instructor Name", students.length);
        for (int i = 0; i < students.length; i++) course.addStudent(students[i], i);

        System.out.println("\n=== Course Summary ===");
        System.out.println(course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent().getName());
        System.out.printf("Course average GPA: %.2f%n", course.courseAverageGPA());

        System.out.println("\n=== Student Array Analysis ===");
        System.out.println("Top GPA student: " + getTopStudent(students).getName());
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        validateArray(arr);
        Student top = null;
        for (Student student : arr) {
            if (student != null && (top == null || student.getGpa() > top.getGpa())) top = student;
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        validateArray(arr);
        int count = 0;
        for (Student student : arr) if (student != null && student.isHonors()) count++;
        return count;
    }

    public static int totalCredits(Student[] arr) {
        validateArray(arr);
        int total = 0;
        for (Student student : arr) if (student != null) total += student.getCredits();
        return total;
    }

    private static void validateArray(Student[] arr) {
        if (arr == null) throw new IllegalArgumentException("Student array cannot be null.");
    }
}
