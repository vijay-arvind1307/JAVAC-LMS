import java.util.ArrayList;
import java.util.List;

public class Course {
    private final String title;
    private final Instructor instructor;
    private final List<Student> enrolledStudents;

    public Course(String title, Instructor instructor) {
        this.title = title;
        this.instructor = instructor;
        this.enrolledStudents = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void enrollStudent(Student student) {
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
        }
    }
}
