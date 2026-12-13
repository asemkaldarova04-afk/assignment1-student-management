import java.util.Locale;

public class Student {
    private static final double MIN_GPA = 0.0;
    private static final double MAX_GPA = 4.0;
    private static final double HONORS_GPA = 3.5;

    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        this.name = requireText(name, "Name");
        this.id = requireText(id, "ID");
        this.major = requireText(major, "Major");
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = requireText(name, "Name");
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = requireText(id, "ID");
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = requireText(major, "Major");
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (!(gpa >= MIN_GPA && gpa <= MAX_GPA)) {
            throw new IllegalArgumentException(
                    "GPA must be between " + MIN_GPA + " and " + MAX_GPA + ", got " + gpa);
        }
        this.gpa = gpa;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative: " + credits);
        }
        this.credits = credits;
    }

    public void addCredits(int c) {
        if (c < 0) {
            throw new IllegalArgumentException("Credits to add cannot be negative: " + c);
        }
        setCredits(credits + c);
    }

    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    public boolean isHonors() {
        return gpa >= HONORS_GPA;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s (ID: %s) | %s | GPA: %.2f | Credits: %d%s",
                name, id, major, gpa, credits, isHonors() ? " | Honors" : "");
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        return value.trim();
    }
}
