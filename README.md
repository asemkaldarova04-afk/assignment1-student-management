# Assignment 1: Student Management System

A small console program in Java. It models students and a course, and uses only the standard library.

## A. Project Overview

The program keeps a list of students, changes their GPA and credits, places them in a course, and prints some statistics. The goal of the assignment is to practise the main object-oriented ideas: classes, private fields, validation inside methods, arrays of objects and composition.

The project has three classes:

- `Student` stores one student's name, ID, major, GPA and credits. It checks each value before saving it, so a student cannot have a GPA of 5.0 or a blank name.
- `Course` has a fixed number of seats, stored in an array of `Student` objects. It places students in seats and calculates the average GPA and the student with the most credits.
- `Main` is the driver program. It creates five students, updates them, builds a course, runs three array-processing methods (`getTopStudent`, `countHonors`, `totalCredits`) and finally tries several invalid operations to show that each one is rejected.

How the learned topics appear in the project:

- **Data types and variables:** `String`, `int`, `double` and `boolean` fields. The GPA limits and the honors threshold are `static final` constants.
- **Conditions:** the setters check their input with `if`. `isHonors()` returns a boolean, and `Course` skips empty seats with `null` checks.
- **Loops:** the average, the counts, the totals and the search for the top student are all `for` loops over arrays.
- **Arrays:** `Course` stores its students in a `Student[]`. `Main` processes a `Student[]` and uses two parallel arrays for the update values.
- **Encapsulation:** every field is `private`. Other classes can only use public methods.
- **Composition:** `Course` holds students and uses only the public methods of `Student`.

Repository structure:

```text
assignment1-student-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   ├── screenshots/
│   ├── uml-diagram.mmd
│   └── uml-diagram.png
├── README.md
└── .gitignore
```

## B. Class Descriptions

### Student

All fields are private:

- `name`, `id`, `major`: text. Empty or blank values are rejected, and spaces at the start and end are removed.
- `gpa`: a `double` between 0.0 and 4.0. It starts at 0.0.
- `credits`: an `int` that cannot be negative. It starts at 0.

**Constructor.** `Student(String name, String id, String major)` sets the three text fields. The GPA and credits start at 0.0 and 0.

**Methods.**

- Getters for all five fields: `getName()`, `getId()`, `getMajor()`, `getGpa()`, `getCredits()`.
- Setters: `setName`, `setId`, `setMajor`, `setGpa`, `setCredits`. Each one checks its value before saving it.
- `addCredits(int c)` adds `c` to the credits. A negative value is rejected.
- `updateGPA(double newGPA)` replaces the GPA. It uses the same check as `setGpa`.
- `isHonors()` returns `true` if the GPA is 3.5 or higher.
- `toString()` returns one line, for example:

  ```text
  Aizada Bekova (ID: S001) | Computer Science | GPA: 3.80 | Credits: 60 | Honors
  ```

If a change is rejected, the object keeps its old value.

### Course

`Course` has three private fields: `courseName`, `instructor` and `students`. `students` is an array of `Student` objects, and `null` means the seat is empty.

**Constructor.** `Course(String courseName, String instructor, int size)` creates a course with `size` empty seats. The size must be greater than 0, and the name and instructor cannot be blank.

**Methods.**

- `addStudent(Student s, int index)` places a student in the seat `index`. It throws an exception if the index is out of range, the seat is already taken, the student is `null`, or a student with the same ID is already enrolled.
- `courseAverageGPA()` returns the average GPA of the enrolled students. An empty course returns 0.0.
- `highestCreditStudent()` returns the enrolled student with the most credits. If two students have the same number of credits, the one in the earlier seat is returned. An empty course returns `null`.
- `toString()` returns the course name, the instructor, the number of enrolled students, the average GPA and the list of seats.

**Composition.** A course contains students, so `Course` holds a `Student[]`. A student can exist without a course, so the link is "has a", not "is a". The assignment calls this composition. In the UML diagram it is drawn with an open diamond, which strictly means aggregation, because the students are created outside the course.

![UML class diagram](docs/uml-diagram.png)

## C. Instructions to Compile and Run

You need a Java Development Kit (JDK), version 8 or newer. The code was tested with JDK 21.

From the `src` folder:

```bash
cd src
javac *.java
java Main
```

Or from the project root, keeping the class files out of the source folder:

```bash
javac -d out src/*.java
java -cp out Main
```

## D. Screenshots

The screenshots show the output of one run of `java Main`, split into four parts.

1. **Students and updates.** Five students are printed before and after their GPA and credits are updated. Honors students are marked, and one major is changed through its setter.
   ![Students before and after the update](docs/screenshots/01-students-and-updates.png)

2. **Course.** Five students are placed in a course with six seats, so one seat stays empty. The output shows the roster, the highest-credit student and the average GPA.
   ![Course summary](docs/screenshots/02-course.png)

3. **Array processing.** The top GPA student, the number of honors students and the total credits for the array of five students.
   ![Array processing](docs/screenshots/03-array-processing.png)

4. **Error handling.** An out-of-range index, a `null` student, a taken seat, a duplicate ID, a GPA of 5.0, negative credits, a blank name and a course with 0 seats are all rejected with a message. The last line shows an empty course.
   ![Error handling](docs/screenshots/04-error-handling.png)

## E. Reflection

The most useful lesson for me was that a class should protect its own data. At first I treated `Student` like a simple container. When I added checks for the GPA and the credits, it became clear that the checks belong inside the class, so no other code can skip them. Arrays of objects were also new. A new `Student[]` is full of `null` values, so every loop has to skip the empty seats, and an empty course needs its own answers, such as an average of 0.0 and no top student. Two details caused problems. The first version of the GPA check, `gpa < 0 || gpa > 4.0`, accepts `NaN`, so I rewrote it as a positive check. The second was that the compiler warned about calling a setter from the constructor, because a subclass could override it before the object is fully built. The constructor now uses a private helper instead.

Encapsulation made the rest of the program simpler. `Course` and `Main` never check whether a GPA is valid, because a `Student` cannot hold an invalid one. If the honors threshold changed, only the constant in `Student` would need to change. The program also split naturally into three parts: student data, the course roster and the driver. Each part can be read and tested on its own, and the error-handling section shows that a rejected change leaves the object as it was.
