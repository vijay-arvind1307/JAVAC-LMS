import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("========================================");
        System.out.println("        WELCOME TO  LMS                 ");
        System.out.println("========================================");

        while (true) {
            System.out.println("\n--- LMS Login ---");
            System.out.print("Enter your email (or 'exit' to quit): ");
            String emailInput = scanner.nextLine().trim();

            if (emailInput.equalsIgnoreCase("exit")) {
                System.out.println("Thank you for using LMS. Goodbye!");
                break;
            }

            if (emailInput.isBlank()) {
                System.out.println("Email cannot be empty.");
                continue;
            }

            User user = LMS.login(emailInput);
            if (user != null) {
                System.out.println("Welcome back, " + user.getName() + "!");
                user.showMenu(scanner);
            } else {
                System.out.println("Login failed. User with this email not found.");
                System.out.println("Tip: Use 'smith@lms.com' (Instructor) or 'john@lms.com' (Student)");
            }
        }
        scanner.close();
    }
}
