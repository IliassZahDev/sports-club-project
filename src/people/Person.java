package people;

public abstract class Person {
	private String lastName;
	private String firstName;
	private String email;
	
	public Person(String lastName, String firstName, String email) {
		this.lastName = lastName.toUpperCase();
		this.firstName = firstName;
	}

	public String getLastName() {
		return this.lastName;
	}
	
	public String getFirstName() {
		return this.firstName;
	}
	
	public String getEmail() {
		return this.email;
	}
	
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	@Override
	public String toString() {
		return lastName + " | " + firstName + " | email: " + email; 
	}
}
