package people;

public abstract class Person {
	String email;
	String lastName;
	String firstName;
	
	public Person(String lastName, String firstName, String email) {
		this.lastName = lastName.toUpperCase();
		this.firstName = String.valueOf(firstName.charAt(0)).toUpperCase() + firstName.substring(1).toLowerCase();
		this.email = email;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getEmail() {
		return email;
	}

	@Override
	public String toString() {
		return lastName + " | " + firstName + " | email: " + email; 
	}
}
