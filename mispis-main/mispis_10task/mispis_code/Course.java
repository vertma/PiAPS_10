import java.util.*;

public class Course {
	private int id;
	private String name;
	private float weeklyDuration; // hours per week
	private List<ResearchAssociate> lecturers;

	public Course(int id, String name, float weeklyDuration) {
		this.id = id;
		this.name = name;
		this.weeklyDuration = weeklyDuration;
		this.lecturers = new ArrayList<>();
	}

	// Геттеры и сеттеры
	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public float getWeeklyDuration() { return weeklyDuration; }
	public void setWeeklyDuration(float weeklyDuration) { this.weeklyDuration = weeklyDuration; }

	public List<ResearchAssociate> getLecturers() { return lecturers; }
	public void addLecturer(ResearchAssociate lecturer) {
		if (!lecturers.contains(lecturer)) {
			lecturers.add(lecturer);
		}
	}
}