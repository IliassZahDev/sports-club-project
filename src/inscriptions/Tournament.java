package inscriptions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import participants.Participant;
import participants.Team;
import people.Adherent;
import people.ExternalParticipant;
import sports.Match;
import sports.Sport;


public class Tournament implements Billable {
// Tournament attributes
  private String tournamentName;
  private Sport sport;
  private int maxParticipants;
  private double registrationFeeMAD;

// Tournament Status TODO: add conditions to manage these attributes
  private boolean isOpenForRegistration=false;
  private boolean hasFinished=false;

// Tournament Management Information
  private List<Match> matches = new ArrayList<>();
  private Map<Participant, Integer /* Points */> standings = new HashMap<>();
  private double tournamentIncome = 0.0; // in MAD
  


//-----------------------------------------------------------------------------------------------------------
// Constructor
  public Tournament(String tournamentName, Sport sport, int maxParticipants, double registrationFeeMAD) {
    this.tournamentName = tournamentName;
    this.sport = sport;
    this.maxParticipants = maxParticipants;
    this.registrationFeeMAD = registrationFeeMAD;
  }

//-----------------------------------------------------------------------------------------------------------
// Tournament attributes getters and setters
  public String getTournamentName() {
    return tournamentName;
  }

  public Sport getSport() {
    return sport;
  }

  public int getMaxParticipants() {
    return maxParticipants;
  }

  public void setMaxParticipants(int maxParticipants) {
    if(maxParticipants < this.standings.size() || !this.isOpenForRegistration) return;
    this.maxParticipants = maxParticipants;
  }
  public double getRegistrationFeeMAD() {
    return registrationFeeMAD;
  }

//-----------------------------------------------------------------------------------------------------------
// Tournament status getters and setters

  public boolean isOpenForRegistration() {
    return this.isOpenForRegistration;
  }

/// Has Finished 
  public boolean hasFinished() {
    return this.hasFinished;
  }

//-----------------------------------------------------------------------------------------------------------
// Tournament management information getters and setters

  public Set<Participant> getParticipants() {
    return this.standings.keySet();
  }

  public void register(Participant participant) {
    if(!this.isOpenForRegistration || this.standings.size() >= this.maxParticipants) return;
    this.standings.put(participant, 0);
    if(this.standings.size() == this.maxParticipants) this.isOpenForRegistration = false;
  }

  public void cancelRegistration(Participant participant) {
    if(this.isOpenForRegistration){
      this.standings.remove(participant);
    }
  }
 
  public List<Match> getMatches() {
    return this.matches;
  }

  public void addMatch(Match match) {
    if (!this.sport.equals(match.getSport()) || !this.hasFinished) return;

    this.matches.add(match);

    Participant participant = match.getParticipant();
    Participant opponentParticipant = match.getOpponentParticipant();

    if(opponentParticipant == null){
      standings.replace(participant , standings.get(participant) + match.result);
    }else{
        switch (match.result) {
            case 0:
                standings.replace(participant , standings.get(participant) + 1);
                standings.replace(opponentParticipant , standings.get(opponentParticipant) + 1);
                break;
            case 1:
                standings.replace(participant , standings.get(participant) + 3);
                break;
            default:
                standings.replace(opponentParticipant , standings.get(opponentParticipant) + 3);
                break;
        }
    }
  }
 
  public double getParticipantPoints(Participant participant){
    return standings.get(participant);
  }

  public Entry<Participant, Integer> getStandings() {
    Set<Map.Entry<Participant, Integer>> standingsMapSet = standings.entrySet();
		List<Map.Entry<Participant, Integer>> standingsMapList = new ArrayList<>(standingsMapSet);
		Entry<Participant, Integer> L = Collections.max(standingsMapList,new StandingsSetter());
    return L;
  }

  @Override
  public double getBill(Participant participant, double registrationFee, int reductionPercentage){
    double bill = registrationFee;
    if(participant instanceof Adherent){
      bill += registrationFee;
      bill -= (bill * reductionPercentage / 100);
    }

    if(participant instanceof ExternalParticipant){
      bill -= (bill * reductionPercentage / 100);
    }

    if(participant instanceof Team team){
      for(Participant member : team.getMembers()){
        if(member instanceof Adherent){
          bill += registrationFee;
          bill -= (bill * reductionPercentage / 100);
        }
        if(member instanceof ExternalParticipant){
          bill -= (bill * reductionPercentage / 100);
        }
      }
    }
    return bill;

  }

  @Override 
  public double getTotalIncome(){
    int totalIncome=0;
    for(Participant participant : this.standings.keySet()){
      totalIncome += getBill(participant, this.getRegistrationFeeMAD(), 30); 
    }
    return totalIncome;
  }

//-----------------------------------------------------------------------------------------------------------
  @Override
  public String toString() {
    return "Tournament{" +
            "Tournament Name='" + tournamentName + '\'' +
            ", Sport=" + sport.getName() +
            ", Max Participants=" + maxParticipants +
            ", Participants=" + standings.size() +
            ", Standings=" + this.standings +
            ", Matches=" + this.matches.size() +
            ", Open For Registration=" + isOpenForRegistration +
            ", Has Finished=" + hasFinished +
            '}';
  }
}
