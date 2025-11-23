import java.util.ArrayList;

public class CourseManagement {
    private static ArrayList<Course> courses = new ArrayList<>();
    private static ArrayList<Student> students = new ArrayList<>();

    public static void addCourse(String courseCode, String courseName, int maxCapacity) {
        for (Course course : courses) {
            if (course.getCourseCode().equals(courseCode)) {
                System.out.println("This course code has already been used.");
                return;
            }
        }
        Course course = new Course(courseCode, courseName, maxCapacity);
        courses.add(course);
        System.out.println("Course successfully added!");
    }

    public static void enrollStudent(Student student, Course course) {
        student.enrollInCourse(course);
    }

    public static void addStudent(Student student) {
        students.add(student);
    }

    public static Student findStudentById(String studentId) {
        for (Student student : students) {
            if (student.getId().equals(studentId)) {
                return student;
            }
        }
        return null;
    }

    public static void assignGrade(Student student, Course course, double grade) {
        student.assignGrade(course, grade);
    }

    public static double calculateOverallGrade(Student student) {
        return student.calculateOverallGrade();
    }

    public static ArrayList<Course> getCourses() {
        return courses;
    }
}
