package inscriptions;

import java.util.Set;

import participants.Participant;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.HashMap;

import sports.Match;
import sports.Sport;

public class Tournament implements Billable {
// Tournament attributes
  private String tournamentName;
  private Sport sport;
  private int maxParticipants;
  private double registrationFee; // in MAD

// Tournament Status
  private boolean isOpenForRegistration=false;
  private boolean hasFinished=false;

// Tournament Management Information 
  private Set<Participant> participants = new HashSet<>();
  private List<Match> matches = new ArrayList<>();
  private Map<Participant, Double /* Points */> standings = new HashMap<>();
  private double tournamentIncome = 0.0; // in MAD
  


// Constructor/////////////////////////////////////////////////////////////////////////////////////////
  public Tournament(String tournamentName, Sport sport, int maxParticipants, double registrationFee) {
    this.tournamentName = tournamentName;
    this.sport = sport;
    this.maxParticipants = maxParticipants;
    this.registrationFee = registrationFee;
  }
////////////////////////////////////////////////////////////////////////////////////////////////////////


// Tournament attributes getters and setters //////////////////////////////////////////////////////////

/// Tournament Name ///////////////////////////////////// 
///
  public String getTournamentName() {
    return tournamentName;
  }

  public void setTournamentName(String tournamentName) {
    this.tournamentName = tournamentName;
  }
///////////////////////////////////////////////////////// 

/// Sport ///////////////////////////////////////////////
/// 
  public Sport getSport() {
    return sport;
  }
  public void setSport(Sport sport) {
    this.sport = sport;
  }
/////////////////////////////////////////////////////////

/// Max Participants ////////////////////////////////////
/// 
  public int getMaxParticipants() {
    return maxParticipants;
  }

  public void setMaxParticipants(int maxParticipants) {
    this.maxParticipants = maxParticipants;
  }
//////////////////////////////////////////////////////////

/// Registration Fee /////////////////////////////////////
/// 
  public double getRegistrationFee() {
    return registrationFee;
  }
  
  public void setRegistrationFee(double registrationFee) {
    this.registrationFee = registrationFee;
  }
///////////////////////////////////////////////////////////
////////////////////////////////////////////////////////////////////////////////////////////////////////

// Tournament status getters and setters ///////////////////////////////////////////////////////////////

/// Is Open For Registration //////////////////////////////
/// 
  public boolean isOpenForRegistration() {
    return this.isOpenForRegistration;
  }

  public void setOpenForRegistration(boolean isOpenForRegistration) {
    this.isOpenForRegistration = isOpenForRegistration;
  }
////////////////////////////////////////////////////////////

/// Has Finished ///////////////////////////////////////////
/// 
  public boolean hasFinished() {
    return this.hasFinished;
  }

  public void setHasFinished(boolean hasFinished) {
    this.hasFinished = hasFinished;
  }
////////////////////////////////////////////////////////////
////////////////////////////////////////////////////////////////////////////////////////////////////////


// Tournament management information getters and setters ///////////////////////////////////////////////
/// Participant management /////////////////////////////////
/// 

  public Set<Participant> getParticipants() {
    return this.participants;
  }

  public void setParticipants(Set<Participant> participants) {
    this.participants = participants;
  }

  @Override
  public void register(Participant participant) {
    this.participants.add(participant);
    this.standings.put(participant, 0.0);
  }

  @Override
  public void cancelRegistration(Participant participant) {
    this.participants.remove(participant);
    this.standings.remove(participant);
  }
////////////////////////////////////////////////////////////

/// Matches management /////////////////////////////////////
/// 
  public List<Match> getMatches() {
    return this.matches;
  }

  public void addMatch(Match match) {
    if (!this.sport.equals(match.getSport())) return;

    this.matches.add(match);

    Participant participant = match.getParticipant();
    Participant opponentParticipant = match.getOpponentParticipant();

    if(opponentParticipant == null){
      standings.replace(participant , standings.get(participant) + match.result);
    }else{
      if(match.result == 0){
        standings.replace(participant , standings.get(participant) + 1);
        standings.replace(opponentParticipant , standings.get(opponentParticipant) + 1);
      }else if(match.result == 1){
        standings.replace(participant , standings.get(participant) + 3);
      }else{
        standings.replace(opponentParticipant , standings.get(opponentParticipant) + 3);
      }
    }
  }
/////////////////////////////////////////////////////////////

/// Points management ///////////////////////////////////////
/// 
  public double getParticipantPoints(Participant participant){
    return standings.get(participant);
  }
/////////////////////////////////////////////////////////////

/// Standing management /////////////////////////////////////
/// 
  public Map<Integer, Participant> getStandings() {
    this.standings = Collections.max(standings,new StandingsSetter());
  }

  public Map<Participant, Double> getTopStandings(int n) {
    Map<Participant, Double> topN = new LinkedHashMap<>();
    int count = 0;
    for (Map.Entry<Participant, Double> entry : standings.entrySet()) {
      if (count++ == n) break;
      topN.put(entry.getKey(), entry.getValue());
    }
    return topN;
  }
//////////////////////////////////////////////////////////////

/// Income management ////////////////////////////////////////
/// 
  public double getTournamentIncome() {
    return tournamentIncome;
  }

  public void setTournamentIncome(double tournamentIncome) {
    this.tournamentIncome = tournamentIncome;
  }

  @Override 
  public double getTotalIncome(){
    int totalIncome=0;
    for(Participant participant : this.participants){
      totalIncome += participant.getBill(this.getRegistrationFee(), 30.0); 
    }
    return totalIncome;
  }
//////////////////////////////////////////////////////////////


  @Override
  public String toString() {
    return "Tournament{" +
            "Tournament Name='" + tournamentName + '\'' +
            ", Sport=" + sport.getName() +
            ", Max Participants=" + maxParticipants +
            ", Participants=" + participants.size() +
            ", Standings=" + this.standings +
            ", Matches=" + this.matches.size() +
            ", Open For Registration=" + isOpenForRegistration +
            ", Has Finished=" + hasFinished +
            '}';
  }
}
