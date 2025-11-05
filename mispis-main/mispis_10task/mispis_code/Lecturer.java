import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchAssociate {
    private List<Course> courses = new ArrayList<>();

    public Lecturer(int ssNo, String name, String email, String field) {
        super(ssNo, name, email, field);
    }

    public void addCourse(Course course) {
        courses.add(course);
        course.addLecturer(this);
    }
}