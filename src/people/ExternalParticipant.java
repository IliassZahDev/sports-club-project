package people;

public class ExternalParticipant extends Person {
	private String idCardNumber;
	private String originClub;
	
	
	public ExternalParticipant(String lastName, String firstName, String email, String idCardNumber, String originClub) {
		super(lastName, firstName, email);
		this.idCardNumber = idCardNumber;
		this.originClub = originClub;
	}


	public String getIdCardNumber() {
		return idCardNumber;
	}

	public String getOriginClub() {
		return originClub;
	}

	public void setIdCardNumber(String idCardNumber) {
		this.idCardNumber = idCardNumber;
	}

	public void setOriginClub(String originClub) {
		this.originClub = originClub;
	}
	
	
}
