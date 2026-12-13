import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Student[] students = createStudents();
        printStudents("New students", students);

        updateStudents(students);
        printStudents("After updating GPA and credits", students);

        demonstrateGettersAndSetters(students[3]);

        Course course = new Course("Object-Oriented Programming", "Dr. John Smith",
                students.length + 1);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("=== Course ===");
        System.out.println(course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent());
        System.out.printf(Locale.US, "Course average GPA: %.2f%n", course.courseAverageGPA());
        System.out.println();

        System.out.println("=== Array processing ===");
        System.out.println("Top GPA student: " + getTopStudent(students));
        System.out.println("Number of honors students: " + countHonors(students));
        System.out.println("Total credits earned: " + totalCredits(students));
        System.out.println();

        demonstrateErrorHandling(course, students[0]);
    }

    public static Student getTopStudent(Student[] arr) {
        if (arr == null) {
            return null;
        }
        Student top = null;
        for (Student student : arr) {
            if (student != null && (top == null || student.getGpa() > top.getGpa())) {
                top = student;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (Student student : arr) {
            if (student != null && student.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int total = 0;
        for (Student student : arr) {
            if (student != null) {
                total += student.getCredits();
            }
        }
        return total;
    }

    private static Student[] createStudents() {
        return new Student[] {
            new Student("Aizada Bekova", "S001", "Computer Science"),
            new Student("Timur Asanov", "S002", "Software Engineering"),
            new Student("Maria Ivanova", "S003", "Information Systems"),
            new Student("Daniel Kim", "S004", "Data Science"),
            new Student("Elena Petrova", "S005", "Cybersecurity")
        };
    }

    private static void updateStudents(Student[] students) {
        double[] gpas = {3.80, 3.20, 3.50, 2.90, 3.95};
        int[] credits = {60, 75, 45, 90, 30};

        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
        }
    }

    private static void printStudents(String title, Student[] students) {
        System.out.println("=== " + title + " ===");
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println();
    }

    private static void demonstrateGettersAndSetters(Student student) {
        System.out.println("=== Getters and setters ===");
        String oldMajor = student.getMajor();
        student.setMajor("Artificial Intelligence");
        System.out.println(student.getName() + ": major changed from "
                + oldMajor + " to " + student.getMajor());
        System.out.println();
    }

    private static void demonstrateErrorHandling(Course course, Student student) {
        System.out.println("=== Error handling ===");
        tryAction("Seat index 10 (out of range)", () -> course.addStudent(student, 10));
        tryAction("Seat index -1", () -> course.addStudent(student, -1));
        tryAction("Null student", () -> course.addStudent(null, 5));
        tryAction("Seat 0 (already taken)", () -> course.addStudent(student, 0));
        tryAction("Same student on a free seat", () -> course.addStudent(student, 5));
        tryAction("GPA 5.0", () -> student.updateGPA(5.0));
        tryAction("Negative credits (-3)", () -> student.addCredits(-3));
        tryAction("Blank name", () -> student.setName("   "));
        tryAction("Course with 0 seats", () -> new Course("Empty", "Nobody", 0));

        Course emptyCourse = new Course("Empty Course", "Nobody", 3);
        Student highest = emptyCourse.highestCreditStudent();
        System.out.printf(Locale.US, "Empty course: average GPA %.2f, highest-credit student: %s%n",
                emptyCourse.courseAverageGPA(), highest == null ? "none" : highest);
    }

    private static void tryAction(String description, Runnable action) {
        try {
            action.run();
            System.out.println(description + " -> accepted (unexpected)");
        } catch (IllegalArgumentException | IllegalStateException | IndexOutOfBoundsException e) {
            System.out.println(description + " -> rejected: "
                    + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
