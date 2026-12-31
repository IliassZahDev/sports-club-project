
import people.Adherent;
import people.ExternalParticipant;
import people.Trainer;

import participants.Team;

import sports.Sport;

import inscriptions.Subscription;
import inscriptions.Tournament;

import java.util.Set;
import java.util.HashSet;

public class Club {
  final String clubName;

  Set<Adherent> adherents = new HashSet<>();
  Set<Sport> sports = new HashSet<>();
  Set<ExternalParticipant> externals = new HashSet<>();
  Set<Trainer> trainers = new HashSet<>();
  Set<Team> teams = new HashSet<>();
  Set<Subscription> subscriptions = new HashSet<>();
  Set<Formation> formations = new HashSet<>();
  Set<Tournament> tournaments = new HashSet<>();

  public Club(String clubName) {
    this.clubName = clubName;
    // get adherent data from file
    // DataHandler.getAdherents(adherents);
  }

}
