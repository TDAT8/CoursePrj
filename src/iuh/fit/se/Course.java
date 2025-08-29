package iuh.fit.se;

/**
 * @description: Course.java - TODO
 * @author: think
 * @version: 1.0
 * @created: Aug 30, 2025 12:10:51 AM
 */

public class Course {
    private String courseID;
    private String courseName;
    private int numOfCredits;

    public Course(String courseID, String courseName, int numOfCredits) {
        if (!courseID.matches("^[A-Z]{3}\\d{3}$"))
            throw new IllegalArgumentException("Mã khóa học phải theo định dạng ABC123");
        if (courseName == null || courseName.trim().isEmpty())
            throw new IllegalArgumentException("Tên khóa học không được rỗng");
        if (numOfCredits <= 0)
            throw new IllegalArgumentException("Số tín chỉ phải > 0");

        this.courseID = courseID;
        this.courseName = courseName;
        this.numOfCredits = numOfCredits;
    }

    public String getCourseID() {
        return courseID;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getNumOfCredits() {
        return numOfCredits;
    }

    @Override
    public String toString() {
        return String.format("%-10s | %-30s | %2d", courseID, courseName, numOfCredits);
    }
}
