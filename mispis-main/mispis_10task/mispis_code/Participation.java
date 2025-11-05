public class Participation {
	private ResearchAssociate employee;
	private Project project;
	private int hours;

	public Participation(ResearchAssociate employee, Project project, int hours) {
		this.employee = employee;
		this.project = project;
		this.hours = hours;
		employee.addParticipation(this);
	}

	// Геттеры
	public ResearchAssociate getEmployee() { return employee; }
	public Project getProject() { return project; }
	public int getHours() { return hours; }
	public void setHours(int hours) { this.hours = hours; }
}