/**
 * @description: This class represents a Course
 * @author: Pham Nguyen Quoc Huy
 * @version: 1.0
 * @created: 4-Sep-2025 11:00:00 PM 
 */
package iuh.fit.is;
/**
 * 
 */

public class CourseList {
    private Course[] courses;
    private int count;
    public CourseList(int size) {
        courses = new Course[size];
        count = 0;
    }
    public boolean addCourse(Course c) { // Thêm
        if (count >= courses.length) return false;
        if (searchCourseById(c.getId()) != null) return false;
        courses[count++] = c;
        return true;
    }
    public boolean removeCourse(String id) { // Xóa
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equals(id)) {
                for (int j = i; j < count - 1; j++) courses[j] = courses[j + 1];
                courses[--count] = null;
                return true;
            }
        }
        return false;
    }
    public Course searchCourseById(String id) { // Tìm theo id
        for (int i = 0; i < count; i++)
            if (courses[i].getId().equals(id)) return courses[i];
        return null;
    }
    public void searchCourseByTitle(String keyword) { // Tìm theo tên đối tượng
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (courses[i].getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(courses[i]);
                found = true;
            }
        }
        if (!found) System.out.println("Not found");
    }
    public void searchCourseByDepartment(String dept) { // Tìm theo khoa
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (courses[i].getDepartment().equalsIgnoreCase(dept)) {
                System.out.println(courses[i]);
                found = true;
            }
        }
        if (!found) System.out.println("Not found");
    }
    public Course findMaxCreditCourse() { // Tìm max tín chỉ
        if (count == 0) return null;
        Course max = courses[0];
        for (int i = 1; i < count; i++)
            if (courses[i].getCredit() > max.getCredit()) max = courses[i];
        return max;
    }
    public String findDepartmentWithMostCourses() { // Tìm khoa có nhiều khóa học nhất
        if (count == 0) return null;
        String dept = null; int max = 0;
        for (int i = 0; i < count; i++) {
            String d = courses[i].getDepartment();
            int c = 0;
            for (int j = 0; j < count; j++)
                if (courses[j].getDepartment().equalsIgnoreCase(d)) c++;
            if (c > max) { max = c; dept = d; }
        }
        return dept;
    }
    public void sortByTitle() { // Sắp xếp theo tên
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (courses[i].getTitle().compareToIgnoreCase(courses[j].getTitle()) > 0) {
                    Course tmp = courses[i];
                    courses[i] = courses[j];
                    courses[j] = tmp;
                }
            }
        }
    }
    public void printCourses() {
        System.out.printf("%-10s %-20s %-5s %-10s\n", "ID", "Title", "Cred", "Dept");
        for (int i = 0; i < count; i++)
            System.out.println(courses[i]);
    }
}
