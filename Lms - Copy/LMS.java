import java.util.ArrayList;
import java.util.List;

public class LMS {
    private static final List<User> users = new ArrayList<>();
    private static final List<Course> courses = new ArrayList<>();

    static {
        // Sample data
        addUser(new Instructor("I1", "Dr. Smith", "smith@lms.com"));
        addUser(new Student("S1", "John Doe", "john@lms.com"));
    }

    public static void addUser(User user) {
        users.add(user);
    }

    public static void addCourse(Course course) {
        courses.add(course);
    }

    public static List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    public static User login(String email) {
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }
        return null;
    }
}
