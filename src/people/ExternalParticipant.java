package people;

import inscriptions.Tournament;
import participants.IndividualParticipant;

public class ExternalParticipant extends Person implements IndividualParticipant {
	private final int idCardNumber;
	String originClub;
	
	public ExternalParticipant(String lastName, String firstName, String email, int idCardNumber, String originClub) {
		super(lastName, firstName, email);
		this.idCardNumber = idCardNumber;
		this.originClub = originClub;
	}

	public int getIdCardNumber() {
		return idCardNumber;
	}

  @Override
  public boolean equals(Object obj) {
    if (obj == null) return false;
    if (!(obj instanceof ExternalParticipant)) return false;

    ExternalParticipant externalParticipant = (ExternalParticipant) obj;
    return this.idCardNumber == (externalParticipant.idCardNumber);
  }
  @Override
  public int hashCode() {
    return idCardNumber;
  }

  @Override
  public int getDiscount() {
    return 0;
  }

  @Override
  public boolean isExternal() {
    return true;
  }
	
  @Override
  public String getName() {
    return this.firstName + " " + this.lastName;
  }

  @Override
  public void addToTournament(Tournament t) {
      if(t.getSport().isIndividual() && t.isOpenForRegistration()){
        t.register(this);
      }
  }

  @Override
  public void RemoveFromTournament(Tournament t) {
    if(!t.isOpenForRegistration()) return;
    t.cancelRegistration(this);
  }

}
