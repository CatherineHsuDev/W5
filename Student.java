import java.util.ArrayList;

public class Student {
    private String name;
    private String id;
    private ArrayList<Course> enrolledCourses;
    private ArrayList<CourseGrade> courseGrades;

    public Student(String name, String id) {
        this.name = name;
        this.id = id;
        this.enrolledCourses = new ArrayList<>();
        this.courseGrades = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getId() { return id; }

    public boolean isEnrolledInCourse(Course course) {
        return enrolledCourses.contains(course);
    }

    public void enrollInCourse(Course course) {
        if (enrolledCourses.contains(course)) {
            System.out.println("Student is already enrolled in this course.");
        } else if (course.canEnrollStudent()) {
            enrolledCourses.add(course);
        } else {
            System.out.println("Course capacity reached. Cannot enroll student.");
        }
    }

    public void assignGrade(Course course, double grade) {
        for (CourseGrade cg : courseGrades) {
            if (cg.getCourse().equals(course)) {
                cg.setGrade(grade);
                return;
            }
        }
        courseGrades.add(new CourseGrade(course, grade));
    }

    public double calculateOverallGrade() {
        if (courseGrades.isEmpty()) return 0;

        double total = 0;
        for (CourseGrade cg : courseGrades) {
            total += cg.getGrade();
        }
        return total / courseGrades.size();
    }

    public class CourseGrade {
        private Course course;
        private double grade;

        public CourseGrade(Course course, double grade) {
            this.course = course;
            this.grade = grade;
        }

        public Course getCourse() { return course; }
        public double getGrade() { return grade; }
        public void setGrade(double grade) { this.grade = grade; }
    }
}
