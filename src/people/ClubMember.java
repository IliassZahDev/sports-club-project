package people;

public class ClubMember extends Person {
  String membershipId;

    public ClubMember(String lastName, String firstName, String email) {
        super(lastName, firstName, email);
    }

    public String getMembershipId() {
        return membershipId;
    }

    public void setMembershipId(String membershipId) {
        this.membershipId = membershipId;
    }
  
}
