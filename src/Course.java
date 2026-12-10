public class Course {
    private String courseName;
    private String instructor;
    private final Student[] students;

    public Course(String courseName, String instructor, int arraySize) {
        if (courseName == null || courseName.trim().isEmpty()) throw new IllegalArgumentException("Course name cannot be empty.");
        if (instructor == null || instructor.trim().isEmpty()) throw new IllegalArgumentException("Instructor cannot be empty.");
        if (arraySize <= 0) throw new IllegalArgumentException("Array size must be positive.");
        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        this.students = new Student[arraySize];
    }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) throw new IllegalArgumentException("Course name cannot be empty.");
        this.courseName = courseName.trim();
    }

    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) {
        if (instructor == null || instructor.trim().isEmpty()) throw new IllegalArgumentException("Instructor cannot be empty.");
        this.instructor = instructor.trim();
    }

    public Student[] getStudents() { return students.clone(); }

    public void addStudent(Student s, int index) {
        if (s == null) throw new IllegalArgumentException("Student cannot be null.");
        if (index < 0 || index >= students.length) throw new IndexOutOfBoundsException("Student index is outside the course array.");
        students[index] = s;
    }

    public double courseAverageGPA() {
        double total = 0.0;
        int count = 0;
        for (Student student : students) {
            if (student != null) { total += student.getGpa(); count++; }
        }
        return count == 0 ? 0.0 : total / count;
    }

    public Student highestCreditStudent() {
        Student highest = null;
        for (Student student : students) {
            if (student != null && (highest == null || student.getCredits() > highest.getCredits())) highest = student;
        }
        return highest;
    }

    @Override
    public String toString() {
        int count = 0;
        for (Student student : students) if (student != null) count++;
        return String.format("Course{name='%s', instructor='%s', enrolled=%d/%d, averageGPA=%.2f}",
                courseName, instructor, count, students.length, courseAverageGPA());
    }
}
