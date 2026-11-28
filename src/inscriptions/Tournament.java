package inscriptions;

import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;

import sports.Sport;

public class Tournament {
  private String tournamentName;
  private Sport sport;
  private int maxParticipants;
  private Set<Participant> participants = new HashSet<>();
  private List<Participant> standings = new ArrayList<>();
  private List<Match> matches = new ArrayList<>();
  private boolean isOpenForRegistration=false;
  private boolean hasFinished=false;

  public Tournament(String tournamentName, Sport sport, int maxParticipants) {
    this.tournamentName = tournamentName;
    this.sport = sport;
    this.maxParticipants = maxParticipants;
  }

  public String getTournamentName() {
    return tournamentName;
  }

  public Sport getSport() {
    return sport;
  }

  public int getMaxParticipants() {
    return maxParticipants;
  }

  public Set<Participant> getParticipants() {
    return participants;
  }

  public List<Participant> getStandings() {
    return standings;
  }

  public List<Participant> getTopNStandings(int n) {
    if (n > standings.size()) {
      n = standings.size();
    }
    return standings.subList(0, n);
  }
  
  public boolean isOpenForRegistration() {
    return isOpenForRegistration;
  }
  
  public boolean hasFinished() {
    return hasFinished;
  }

  public List<Match> getMatches() {
    return matches;
  }

  public void addMatch(Match match) {
    this.matches.add(match);
  }

  public void setTournamentName(String tournamentName) {
    this.tournamentName = tournamentName;
  }

  public void setSport(Sport sport) {
    this.sport = sport;
  }

  public void setMaxParticipants(int maxParticipants) {
    this.maxParticipants = maxParticipants;
  }

  public void addParticipants(Set<Participant> participants) {
    this.participants.addAll(participants);
  }

  public void addParticipant(Participant participant) {
    this.participants.add(participant);
  }

  public void removeParticipant(Participant participant) {
    this.participants.remove(participant);
  }

  public void setParticipants(Set<Participant> participants) {
    this.participants = participants;
  }


  public void setStandings(List<Participant> standings) {
    this.standings = standings;
  }

  public void setOpenForRegistration(boolean isOpenForRegistration) {
    this.isOpenForRegistration = isOpenForRegistration;
  }

  public void setHasFinished(boolean hasFinished) {
    this.hasFinished = hasFinished;
  }

  @Override
  public String toString() {
    return "Tournament{" +
            "Tournament Name='" + tournamentName + '\'' +
            ", Sport=" + sport.getSportName() +
            ", Max Participants=" + maxParticipants +
            ", Participants=" + participants.size() +
            ", Standings=" + standings +
            ", Matches=" + matches.size() +
            ", Open For Registration=" + isOpenForRegistration +
            ", Has Finished=" + hasFinished +
            '}';
  }
}
