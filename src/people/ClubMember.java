package people;

public abstract class ClubMember extends Person {
  private String membershipId;
  private String membershipType;
  static int adherentCount = 0;
  static int trainerCount = 0;

  public ClubMember(String lastName, String firstName, String email) {
    super(lastName, firstName, email);
    if(this instanceof Adherent) {
      this.membershipType = "ADH";
    } else if (this instanceof Trainer) {
      this.membershipType = "TRN";
    }
    if(this.getMembershipId().length() < 5) {
      this.setMembershipId(String.format("%05d", this instanceof Adherent ? adherentCount : trainerCount));
    }
  }

  public String getMembershipId() {
    return membershipId;
  }

  public void setMembershipId(String membershipId) {
    this.membershipId = membershipId;
  }

  public String getMembershipType() {
    return membershipType;
  }
}
