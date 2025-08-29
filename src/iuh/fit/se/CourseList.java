package iuh.fit.se;


/**
 * @description: CourseList.java - TODO
 * @author: think
 * @version: 1.0
 * @created: Aug 30, 2025 12:12:36 AM
 */


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Lớp quản lý danh sách các khóa học
 */
public class CourseList {
    private ArrayList<Course> list;

    public CourseList() {
        list = new ArrayList<>();
    }

    public boolean addCourse(Course c) {
        for (Course existing : list) {
            if (existing.getCourseID().equalsIgnoreCase(c.getCourseID())) {
                return false; // Mã khóa học trùng
            }
        }
        list.add(c);
        return true;
    }

    public boolean removeCourse(String id) {
        return list.removeIf(new java.util.function.Predicate<Course>() {
            @Override
            public boolean test(Course c) {
                return c.getCourseID().equalsIgnoreCase(id);
            }
        });
    }

    public Course findCourse(String id) {
        for (Course c : list) {
            if (c.getCourseID().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    public void sortByName() {
        Collections.sort(list, new Comparator<Course>() {
            @Override
            public int compare(Course c1, Course c2) {
                return c1.getCourseName().compareToIgnoreCase(c2.getCourseName());
            }
        });
    }

    public void sortByCreditDescending() {
        Collections.sort(list, new Comparator<Course>() {
            @Override
            public int compare(Course c1, Course c2) {
                return Integer.compare(c2.getNumOfCredits(), c1.getNumOfCredits());
            }
        });
    }

    public void showAll() {
        if (list.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }

        System.out.printf("%-10s | %-30s | %s\n", "Mã KH", "Tên khóa học", "Tín chỉ");
        System.out.println("------------------------------------------------------------");
        for (Course c : list) {
            System.out.println(c);
        }
    }

    public int getTotalCourse() {
        return list.size();
    }
}
