package sports;

import participants.Participant;

public class Match {
  private final Sport sport;
  private final Participant participant;
  private final Participant opponentParticipant;
  public int result;

  public Match(Sport sport, Participant participant, int result) {
    // Throw exception if the constructing data is unhomogenius
    // if (!sport.isIndividual()) throw
    // IndividualSport individualSport = (IndividualSport) sport;
    // if (individualSport.requiresOpponent()) throw
    this.sport = sport;
    this.participant = participant;
    this.opponentParticipant = null;
    this.result = result;
  }
  public Match(Sport sport, Participant participant, Participant opponentParticipant, int result) {
    // Throw exception if the constructing data is unhomogenius
    // if (sport.isIndividual()) throw
    this.sport = sport;
    this.participant = participant;
    this.opponentParticipant = opponentParticipant;
    this.result = result;
  }

  public Sport getSport() {
    return this.sport;
  }
  public Participant getParticipant() {
    return this.participant;
  }
  public Participant getOpponentParticipant() {
    return this.opponentParticipant;
  }

}
