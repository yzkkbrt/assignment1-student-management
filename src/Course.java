/**
 * Stores enrolled students and calculates course-level information.
 * A course has student records and uses them for its summary calculations.
 */
public final class Course {
    private String courseName;
    private String instructor;
    private final Student[] students;

    /**
     * Creates a course with a fixed capacity for enrolled students.
     *
     * @param courseName non-empty course name
     * @param instructor non-empty instructor name
     * @param arraySize positive enrollment capacity
     */
    public Course(String courseName, String instructor, int arraySize) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor cannot be empty.");
        }
        if (arraySize <= 0) {
            throw new IllegalArgumentException("Array size must be positive.");
        }
        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        this.students = new Student[arraySize];
    }

    /** @return the course name */
    public String getCourseName() {
        return courseName;
    }

    /** @param courseName non-empty course name */
    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }
        this.courseName = courseName.trim();
    }

    /** @return the instructor's name */
    public String getInstructor() {
        return instructor;
    }

    /** @param instructor non-empty instructor name */
    public void setInstructor(String instructor) {
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor cannot be empty.");
        }
        this.instructor = instructor.trim();
    }

    /** @return a copy of the enrollment array */
    public Student[] getStudents() {
        return students.clone();
    }

    /**
     * Enrolls a student at the requested array position.
     *
     * @param student non-null student to enroll
     * @param index valid position in the course array
     */
    public void addStudent(Student student, int index) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Student index is outside the course array.");
        }
        if (students[index] != null) {
            throw new IllegalStateException("The selected course position is already occupied.");
        }
        students[index] = student;
    }

    /** @return the average GPA of enrolled students, or 0.0 when the course is empty */
    public double courseAverageGPA() {
        double total = 0.0;
        int count = 0;
        for (Student student : students) {
            if (student != null) {
                total += student.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : total / count;
    }

    /** @return the enrolled student with the most credits, or null when empty */
    public Student highestCreditStudent() {
        Student highest = null;
        for (Student student : students) {
            if (student != null
                    && (highest == null || student.getCredits() > highest.getCredits())) {
                highest = student;
            }
        }
        return highest;
    }

    /** @return a readable course summary */
    @Override
    public String toString() {
        int count = 0;
        for (Student student : students) {
            if (student != null) {
                count++;
            }
        }
        return String.format(
                "Course{name='%s', instructor='%s', enrolled=%d/%d, averageGPA=%.2f}",
                courseName, instructor, count, students.length, courseAverageGPA());
    }
}
