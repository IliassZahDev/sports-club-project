package participants;

import inscriptions.Tournament;

public interface Participant {
  public void  addToTournament(Tournament tournament);
  public void RemoveFromTournament(Tournament tournament);
  public String getName();
}
