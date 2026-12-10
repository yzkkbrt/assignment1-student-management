/**
 * Represents a student and validates the student's academic information.
 */
public final class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    /**
     * Creates a student with a name, ID, and major. GPA and credits start at zero.
     *
     * @param name student's full name
     * @param id student's identifier
     * @param major student's area of study
     */
    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }

    /** @return the student's name */
    public String getName() {
        return name;
    }

    /** @param name non-empty student name */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    /** @return the student's identifier */
    public String getId() {
        return id;
    }

    /** @param id non-empty student identifier */
    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be empty.");
        }
        this.id = id.trim();
    }

    /** @return the student's major */
    public String getMajor() {
        return major;
    }

    /** @param major non-empty area of study */
    public void setMajor(String major) {
        if (major == null || major.trim().isEmpty()) {
            throw new IllegalArgumentException("Major cannot be empty.");
        }
        this.major = major.trim();
    }

    /** @return the student's GPA */
    public double getGpa() {
        return gpa;
    }

    /** @param gpa GPA value between 0.0 and 4.0 */
    public void setGpa(double gpa) {
        updateGPA(gpa);
    }

    /** @return the student's earned credits */
    public int getCredits() {
        return credits;
    }

    /** @param credits non-negative earned credits */
    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative.");
        }
        this.credits = credits;
    }

    /** Adds earned credits to the student's total. */
    public void addCredits(int creditsToAdd) {
        if (creditsToAdd < 0) {
            throw new IllegalArgumentException("Credits to add cannot be negative.");
        }
        credits += creditsToAdd;
    }

    /** Updates the GPA after checking that it is in the 0.0-4.0 range. */
    public void updateGPA(double newGPA) {
        if (Double.isNaN(newGPA) || Double.isInfinite(newGPA)
                || newGPA < 0.0 || newGPA > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0.");
        }
        gpa = newGPA;
    }

    /** @return true when this student's GPA meets the honors threshold of 3.5 */
    public boolean isHonors() {
        return gpa >= 3.5;
    }

    /** @return a readable summary of the student's record */
    @Override
    public String toString() {
        return String.format(
                "Student{name='%s', id='%s', major='%s', gpa=%.2f, credits=%d, honors=%s}",
                name, id, major, gpa, credits, isHonors());
    }
}
