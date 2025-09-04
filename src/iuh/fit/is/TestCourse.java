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

import java.util.Scanner;
public class TestCourse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CourseList list = new CourseList(10); 
        while (true) {
            System.out.println("\n--- COURSE MENU ---");
            System.out.println("1. Add course");
            System.out.println("2. Show all courses");
            System.out.println("3. Remove course by ID");
            System.out.println("4. Search course by ID");
            System.out.println("5. Search courses by Title (keyword)");
            System.out.println("6. Search courses by Department");
            System.out.println("7. Sort courses by Title");
            System.out.println("8. Find courses with Max Credit");
            System.out.println("9. Find Department with Most Courses");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1: {
                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Credit: ");
                    int credit = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Department: ");
                    String dept = sc.nextLine();
                    try {
                        Course c = new Course(id, title, credit, dept);
                        if (list.addCourse(c)) {
                            System.out.println("Added!");
                        } else {
                            System.out.println("Cannot add (ID exists or list full).");
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 2: {
                    list.printCourses();
                    break;
                }
                case 3: {
                    System.out.print("Enter ID to remove: ");
                    String id = sc.nextLine();
                    System.out.println(list.removeCourse(id) ? "Removed!" : "Not found");
                    break;
                }
                case 4: {
                    System.out.print("Enter ID to search: ");
                    Course c = list.searchCourseById(sc.nextLine());
                    System.out.println(c != null ? c : "Not found");
                    break;
                }
                case 5: {
                    System.out.print("Enter Title keyword: ");
                    list.searchCourseByTitle(sc.nextLine());
                    break;
                }
                case 6: {
                    System.out.print("Enter Department: ");
                    list.searchCourseByDepartment(sc.nextLine());
                    break;
                }
                case 7: {
                    list.sortByTitle();
                    System.out.println("Sorted by Title!");
                    break;
                }
                case 8: {
                    list.findMaxCreditCourse();
                    break;
                }
                case 9: {
                    String dept = list.findDepartmentWithMostCourses();
                    System.out.println("Department with most courses: " + dept);
                    break;
                }
                case 0: {
                    System.out.println("Bye!");
                    sc.close();
                    return;
                }
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}


