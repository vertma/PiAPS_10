import java.util.*;

public class Institute {
	private String name;
	private String address;
	private List<ResearchAssociate> researchAssociates;

	public Institute(String name, String address) {
		this.name = name;
		this.address = address;
		this.researchAssociates = new ArrayList<>();
	}

	// Геттеры и сеттеры
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getAddress() { return address; }
	public void setAddress(String address) { this.address = address; }

	public List<ResearchAssociate> getResearchAssociates() { return researchAssociates; }
	protected void addResearchAssociate(ResearchAssociate ra) {
		if (!researchAssociates.contains(ra)) {
			researchAssociates.add(ra);
		}
	}
}