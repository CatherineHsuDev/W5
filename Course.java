public class Course {
    private String courseCode;
    private String courseName;
    private int maxCapacity;
    private int enrolledStudents;
    private static int totalEnrolledCount = 0;

    public Course(String courseCode, String courseName, int maxCapacity) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.maxCapacity = maxCapacity;
        this.enrolledStudents = 0;
    }

    public String getCourseCode() { return courseCode; }
    public String getCourseName() { return courseName; }
    public int getMaxCapacity() { return maxCapacity; }

    public static int getTotalEnrolledStudents() {
        return totalEnrolledCount;
    }

    public boolean canEnrollStudent() {
        if (enrolledStudents < maxCapacity) {
            enrolledStudents++;
            totalEnrolledCount++;
            return true;
        }
        return false;
    }
}
