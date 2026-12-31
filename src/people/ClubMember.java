package people;

public abstract class ClubMember extends Person {
  private final String membershipId;

  public ClubMember(String lastName, String firstName, String email, String membershipType, int count) {
    super(lastName, firstName, email);
    
    this.membershipId = membershipType + String.format("%05d", count);
  }
  
  public String getMembershipId() {
    return membershipId;
  }
}