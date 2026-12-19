package participants;

import inscriptions.Tournament;
import java.util.HashSet;
import java.util.Set;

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

  @Override
  public void addToTournament(Tournament t) {
      if(!t.getSport().isIndividual() && t.isOpenForRegistration()){
        t.register(this);
      }
  }

  @Override
  public void RemoveFromTournament(Tournament t) {
    if(!t.isOpenForRegistration()) return;
    t.cancelRegistration(this);
  }

  

}
