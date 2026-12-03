package people;

public class ExternalParticipant extends Person {
	private String idCardNumber;
	String originClub;
	
	
	public ExternalParticipant(String lastName, String firstName, String email, String idCardNumber, String originClub) {
		super(lastName, firstName, email);
		this.idCardNumber = idCardNumber;
		this.originClub = originClub;
	}

	public String getIdCardNumber() {
		return idCardNumber;
	}

  @Override
  public boolean equals(Object obj) {
    if (obj == null) return false;
    if (!(obj instanceof ExternalParticipant)) return false;

    ExternalParticipant externalParticipant = (ExternalParticipant) obj;
    return this.idCardNumber == (externalParticipant.idCardNumber);
  }
	
}
