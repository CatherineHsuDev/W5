import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\nCourse Enrollment and Grade Management System");
            System.out.println("1. Add a new course");
            System.out.println("2. Enroll a student in a course");
            System.out.println("3. Assign a grade to a student");
            System.out.println("4. Calculate overall grade for a student");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 5.");
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Enter course code: ");
                        String courseCode = scanner.nextLine();
                        if (CourseManagement.getCourses().stream().anyMatch(course -> course.getCourseCode().equals(courseCode))) {
                            System.out.println("This course code has already been used.");
                            break;
                        }
                        System.out.print("Enter course name: ");
                        String courseName = scanner.nextLine();
                        System.out.print("Enter maximum capacity: ");
                        int maxCapacity = Integer.parseInt(scanner.nextLine());
                        CourseManagement.addCourse(courseCode, courseName, maxCapacity);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid capacity. Please enter a valid number.");
                    }
                    break;

                case 2:
                    System.out.print("Enter student name: ");
                    String studentName = scanner.nextLine();
                    System.out.print("Enter student ID: ");
                    String studentId = scanner.nextLine();

                    Student student = CourseManagement.findStudentById(studentId);
                    if (student == null) {
                        student = new Student(studentName, studentId);
                        CourseManagement.addStudent(student);
                    }

                    System.out.print("Enter course code to enroll in: ");
                    String code = scanner.nextLine();
                    Course courseToEnroll = null;
                    for (Course course : CourseManagement.getCourses()) {
                        if (course.getCourseCode().equals(code)) {
                            courseToEnroll = course;
                            break;
                        }
                    }
                    if (courseToEnroll != null) {
                        if (!student.isEnrolledInCourse(courseToEnroll)) {
                            CourseManagement.enrollStudent(student, courseToEnroll);
                            System.out.println("Student enrolled successfully in " + courseToEnroll.getCourseCode() + ".");
                        } else {
                            System.out.println("Student is already enrolled in this course.");
                        }
                    } else {
                        System.out.println("Course not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter student ID: ");
                    studentId = scanner.nextLine();
                    student = CourseManagement.findStudentById(studentId);
                    if (student == null) {
                        System.out.println("Student not found.");
                        break;
                    }
                    System.out.print("Enter course code: ");
                    code = scanner.nextLine();
                    Course course = null;
                    for (Course c : CourseManagement.getCourses()) {
                        if (c.getCourseCode().equals(code)) {
                            course = c;
                            break;
                        }
                    }
                    if (course == null) {
                        System.out.println("Course not found.");
                        break;
                    }
                    System.out.print("Enter grade: ");
                    double grade;
                    try {
                        grade = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid grade. Please enter a valid number.");
                        break;
                    }
                    CourseManagement.assignGrade(student, course, grade);
                    break;

                case 4:
                    System.out.print("Enter student ID: ");
                    studentId = scanner.nextLine();
                    student = CourseManagement.findStudentById(studentId);
                    if (student == null) {
                        System.out.println("Student not found.");
                        break;
                    }
                    double overall = CourseManagement.calculateOverallGrade(student);
                    System.out.println("Overall grade for student " + student.getName() + " (ID: " + student.getId() + "): " + overall);
                    break;

                case 5:
                    running = false;
                    System.out.println("Goodbye! Thank you for using the Course Enrollment and Grade Management System.");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }
}
