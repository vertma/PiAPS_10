import java.util.*;

public class Faculty {
	private String name;
	private Employee dean;
	private List<Institute> institutes;

	public Faculty(String name, Employee dean) {
		this.name = name;
		this.dean = dean;
		this.institutes = new ArrayList<>();
	}

	// Геттеры и сеттеры
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public Employee getDean() { return dean; }
	public void setDean(Employee dean) { this.dean = dean; }

	public List<Institute> getInstitutes() { return institutes; }
	public void addInstitute(Institute institute) {
		if (!institutes.contains(institute)) {
			institutes.add(institute);
		}
	}
}