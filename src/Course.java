import java.util.Locale;

public class Course {
    private final String courseName;
    private final String instructor;
    private final Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive: " + size);
        }
        this.courseName = requireText(courseName, "Course name");
        this.instructor = requireText(instructor, "Instructor");
        this.students = new Student[size];
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public void addStudent(Student s, int index) {
        if (s == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException(
                    "Index " + index + " is out of range 0.." + (students.length - 1));
        }
        if (students[index] != null) {
            throw new IllegalStateException("Seat " + index + " is already taken");
        }
        if (isEnrolled(s.getId())) {
            throw new IllegalArgumentException("Student " + s.getId() + " is already enrolled");
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student student : students) {
            if (student != null) {
                sum += student.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    public Student highestCreditStudent() {
        Student best = null;
        for (Student student : students) {
            if (student != null && (best == null || student.getCredits() > best.getCredits())) {
                best = student;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        StringBuilder summary = new StringBuilder();
        summary.append(String.format(Locale.US,
                "Course: %s | Instructor: %s | Enrolled: %d/%d | Average GPA: %.2f",
                courseName, instructor, enrolledCount(), students.length, courseAverageGPA()));

        for (int i = 0; i < students.length; i++) {
            String seat = students[i] == null ? "(empty)" : students[i].getName();
            summary.append(System.lineSeparator())
                    .append("  [").append(i).append("] ").append(seat);
        }
        return summary.toString();
    }

    private int enrolledCount() {
        int count = 0;
        for (Student student : students) {
            if (student != null) {
                count++;
            }
        }
        return count;
    }

    private boolean isEnrolled(String id) {
        for (Student student : students) {
            if (student != null && student.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        return value.trim();
    }
}
