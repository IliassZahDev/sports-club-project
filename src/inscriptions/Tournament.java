package inscriptions;

import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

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
  private Map<Participant, Double /* Points */> points = new HashMap<>();
  private Map<Integer /* Standing */, Participant > standings = new HashMap<>();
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
  @Override
  public double getRegistrationFee() {
    return registrationFee;
  }
  
  @Override
  public void setRegistrationFee(double registrationFee) {
    this.registrationFee = registrationFee;
  }
///////////////////////////////////////////////////////////
////////////////////////////////////////////////////////////////////////////////////////////////////////

// Tournament status getters and setters ///////////////////////////////////////////////////////////////

/// Is Open For Registration //////////////////////////////
/// 
  public boolean isOpenForRegistration() {
    return isOpenForRegistration;
  }

  public void setOpenForRegistration(boolean isOpenForRegistration) {
    this.isOpenForRegistration = isOpenForRegistration;
  }
////////////////////////////////////////////////////////////

/// Has Finished ///////////////////////////////////////////
/// 
  public boolean hasFinished() {
    return hasFinished;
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
    return participants;
  }

  public void setParticipants(Set<Participant> participants) {
    this.participants = participants;
  }

  public void addParticipants(Set<Participant> participants) { //Add multiple participants
    this.participants.addAll(participants);
  }

  @Override
  public void register(Participant participant) { //Add just one participant
    this.participants.add(participant);
  }

  public void removeParticipant(Participant participant) {
    this.participants.remove(participant);
  }
////////////////////////////////////////////////////////////

/// Matches management /////////////////////////////////////
/// 
  public List<Match> getMatches() {
    return matches;
  }

  public void addMatch(Match match) {
    this.matches.add(match);
    if(match.secondOponent == null){
      points.replace(match.firstOponent , points.get(match.firstOponent) + match.result);
    }else{
      if(match.result == 0){
        points.replace(match.firstOponent , points.get(match.firstOponent) + 1);
        points.replace(match.secondOponent , points.get(match.secondOponent) + 1);
      }else if(result == 1){
        points.replace(match.firstOponent , points.get(match.firstOponent) + 3);
      }else{
        points.replace(match.secondOponent , points.get(match.secondOponent) + 3);
      }
    }
  }
/////////////////////////////////////////////////////////////

/// Points management ///////////////////////////////////////
/// 
  public double getParticipantPoints(Participant participant){
    return points.get(participant);
  }
/////////////////////////////////////////////////////////////

/// Standing management /////////////////////////////////////
/// 
  public Map<Integer, Participant> getStandings() {
    return standings;
  }

  public List<Participant> getTopStandings(int n) {
    Participant[] topN = new Participant[n]; 
    if (n > standings.size()) {
      n = standings.size();
    }
    for(int i=0; i<n ; i++){
      topN[i]=standings.get(i);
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
    for(Participant participant : participants){
      totalIncome += participant.getBill(); 
    }
    return totalIncome;
  }
//////////////////////////////////////////////////////////////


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
