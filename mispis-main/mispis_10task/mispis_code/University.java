import java.util.*;

public class University {
    private String name;
    private List<Faculty> faculties;
    private static int totalEmployees = 0;

    public University(String name) {
        this.name = name;
        this.faculties = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Faculty> getFaculties() { return faculties; }
    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }

    // Учёт сотрудников (можно вызывать при создании)
    public static void registerEmployee() {
        totalEmployees++;
    }

    public static int getTotalEmployees() {
        return totalEmployees;
    }
}