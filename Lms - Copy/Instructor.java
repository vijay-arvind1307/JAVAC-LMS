import java.util.Scanner;

public class Instructor extends User {
    public Instructor(String id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public void showMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Instructor Menu (" + getName() + ") ---");
            System.out.println("1. Create Course");
            System.out.println("2. Logout");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    createCourse(scanner);
                    break;
                case "2":
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void createCourse(Scanner scanner) {
        System.out.print("Enter Course Title: ");
        String title = scanner.nextLine();
        if (title.isBlank()) {
            System.out.println("Course title cannot be empty.");
            return;
        }
        LMS.addCourse(new Course(title, this));
        System.out.println("Course '" + title + "' created successfully!");
    }
}
