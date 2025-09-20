import java.util.*;

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Course {
    int id;
    String title;

    Course(int id, String title) {
        this.id = id;
        this.title = title;
    }
}

class Enrollment {
    Student student;
    Course course;

    Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
    }
}

public class StudentManagementSystem {
    static Scanner scanner = new Scanner(System.in);
    static List<Student> students = new ArrayList<>();
    static List<Course> courses = new ArrayList<>();
    static List<Enrollment> enrollments = new ArrayList<>();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Enroll Student in Course");
            System.out.println("4. View Students");
            System.out.println("5. View Courses");
            System.out.println("6. View Enrollments");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addCourse();
                case 3 -> enrollStudent();
                case 4 -> viewStudents();
                case 5 -> viewCourses();
                case 6 -> viewEnrollments();
                case 7 -> System.out.println("Exiting program.");
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 7);
    }

    static void addStudent() {
        System.out.print("Enter student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        students.add(new Student(id, name));
        System.out.println("Student added successfully.");
    }

    static void addCourse() {
        System.out.print("Enter course ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter course title: ");
        String title = scanner.nextLine();

        courses.add(new Course(id, title));
        System.out.println("Course added successfully.");
    }

    static void enrollStudent() {
        System.out.print("Enter student ID to enroll: ");
        int studentId = scanner.nextInt();
        System.out.print("Enter course ID to enroll in: ");
        int courseId = scanner.nextInt();

        Student student = findStudentById(studentId);
        Course course = findCourseById(courseId);

        if (student == null || course == null) {
            System.out.println("Student or Course not found.");
            return;
        }

        enrollments.add(new Enrollment(student, course));
        System.out.println("Enrollment successful.");
    }

    static void viewStudents() {
        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            System.out.println("ID: " + s.id + ", Name: " + s.name);
        }
    }

    static void viewCourses() {
        System.out.println("\n--- Course List ---");
        for (Course c : courses) {
            System.out.println("ID: " + c.id + ", Title: " + c.title);
        }
    }

    static void viewEnrollments() {
        System.out.println("\n--- Enrollments ---");
        for (Enrollment e : enrollments) {
            System.out.println("Student: " + e.student.name + " -> Course: " + e.course.title);
        }
    }

    static Student findStudentById(int id) {
        for (Student s : students) {
            if (s.id == id) return s;
        }
        return null;
    }

    static Course findCourseById(int id) {
        for (Course c : courses) {
            if (c.id == id) return c;
        }
        return null;
    }
}
