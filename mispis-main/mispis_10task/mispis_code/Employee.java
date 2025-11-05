public abstract class Employee {
	protected int socialSecurityNumber;
	protected String name;
	protected String email;

	public Employee(int socialSecurityNumber, String name, String email) {
		this.socialSecurityNumber = socialSecurityNumber;
		this.name = name;
		this.email = email;
	}

	// Геттеры и сеттеры
	public int getSocialSecurityNumber() { return socialSecurityNumber; }
	public void setSocialSecurityNumber(int socialSecurityNumber) { this.socialSecurityNumber = socialSecurityNumber; }

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
}