import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Student extends User {
    private final List<Course> enrolledCourses;

    public Student(String id, String name, String email) {
        super(id, name, email);
        this.enrolledCourses = new ArrayList<>();
    }

    @Override
    public void showMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Student Menu (" + getName() + ") ---");
            System.out.println("1. View Available Courses");
            System.out.println("2. Enroll in Course");
            System.out.println("3. View My Enrolled Courses");
            System.out.println("4. Logout");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    viewAvailableCourses();
                    break;
                case "2":
                    enrollInCourse(scanner);
                    break;
                case "3":
                    viewMyCourses();
                    break;
                case "4":
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void viewAvailableCourses() {
        List<Course> allCourses = LMS.getAllCourses();
        if (allCourses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        System.out.println("\n--- Available Courses ---");
        for (int i = 0; i < allCourses.size(); i++) {
            System.out.println((i + 1) + ". " + allCourses.get(i).getTitle() + " (Instructor: " + allCourses.get(i).getInstructor().getName() + ")");
        }
    }

    private void enrollInCourse(Scanner scanner) {
        List<Course> allCourses = LMS.getAllCourses();
        if (allCourses.isEmpty()) {
            System.out.println("No courses available to enroll.");
            return;
        }
        viewAvailableCourses();
        System.out.print("Enter course number to enroll: ");
        try {
            int courseNum = Integer.parseInt(scanner.nextLine());
            if (courseNum > 0 && courseNum <= allCourses.size()) {
                Course selectedCourse = allCourses.get(courseNum - 1);
                if (enrolledCourses.contains(selectedCourse)) {
                    System.out.println("You are already enrolled in this course.");
                } else {
                    selectedCourse.enrollStudent(this);
                    enrolledCourses.add(selectedCourse);
                    System.out.println("Successfully enrolled in " + selectedCourse.getTitle());
                }
            } else {
                System.out.println("Invalid course number.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }

    private void viewMyCourses() {
        if (enrolledCourses.isEmpty()) {
            System.out.println("You are not enrolled in any courses.");
            return;
        }
        System.out.println("\n--- My Enrolled Courses ---");
        for (Course course : enrolledCourses) {
            System.out.println("- " + course.getTitle() + " (Instructor: " + course.getInstructor().getName() + ")");
        }
    }
}
