package participants;

import java.util.Set;
import java.util.HashSet;

public class Team implements Participant {

  String name;
  private Set<IndividualParticipant> members = new HashSet<>();
  IndividualParticipant captain;

  public Team(String name) {
    this.name = name;
  }

  // Can add exceptions for member existance
  public void addMember(IndividualParticipant newMember) {
    members.add(newMember);
  }
  // Can add exceptions for member existance
  public void removeMember(IndividualParticipant memberToDelete) {
    members.remove(memberToDelete);
  }

  public Set<IndividualParticipant> getMembers() {
    return this.members;
  }

  @Override
  public String getName() {
    return this.name;
  }

}
