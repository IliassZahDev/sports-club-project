package people;

public class Person {
	private int id;
	private String lastName;
	private String firstName;
	private String email;
	static int idCounter=0;
	
	public Person(String lastName, String firstName, String email) {
		this.id = ++idCounter;
		this.lastName = lastName.toUpperCase();
		this.firstName = firstName;
	}
	
	public int getId() {
		return this.id;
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
		return id + " | " + lastName + " | " + firstName + " | email: " + email; 
	}
}
