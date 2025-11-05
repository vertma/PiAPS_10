import java.util.*;

public class ResearchAssociate extends Employee {
	private String fieldOfStudy;
	private List<Institute> institutes; // кафедры, к которым прикреплён
	private List<Participation> participations; // участие в проектах

	public ResearchAssociate(int socialSecurityNumber, String name, String email, String fieldOfStudy) {
		super(socialSecurityNumber, name, email);
		this.fieldOfStudy = fieldOfStudy;
		this.institutes = new ArrayList<>();
		this.participations = new ArrayList<>();
	}

	// Геттеры и сеттеры
	public String getFieldOfStudy() { return fieldOfStudy; }
	public void setFieldOfStudy(String fieldOfStudy) { this.fieldOfStudy = fieldOfStudy; }

	public List<Institute> getInstitutes() { return institutes; }
	public void addInstitute(Institute institute) {
		if (!institutes.contains(institute)) {
			institutes.add(institute);
			institute.addResearchAssociate(this);
		}
	}

	public List<Participation> getParticipations() { return participations; }
	public void addParticipation(Participation p) {
		if (!participations.contains(p)) {
			participations.add(p);
		}
	}

	// Метод для преподавания курса (роль Lecturer)
	public void teachCourse(Course course) {
		course.addLecturer(this);
	}
}