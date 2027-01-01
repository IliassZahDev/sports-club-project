
import data.DataHandler;
import exceptions.SubscriptionExceededException;
import inscriptions.Subscription;
import inscriptions.Tournament;
import java.io.IOException;
import java.text.ParseException;
import java.util.HashSet;
import java.util.Set;
import participants.Team;
import people.Adherent;
import people.ClubMember;
import people.ExternalParticipant;
import people.Trainer;
import sports.Sport;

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

  public Club(String clubName) throws IOException, ParseException {
    this.clubName = clubName;
    addSubscription(new Subscription("Mensuel", 200, 1));
    addSubscription(new Subscription("Trimestriel", 500, 3));
    addSubscription(new Subscription("Annuel", 1800, 12));
    DataHandler.getAdherents(adherents, subscriptions);
  }

//-----------------------------------------------------------------------------------------------------------
// Adherents
  public void addAdherent(Adherent adherent) throws IOException {
    if (adherents.add(adherent)) {
      DataHandler.addAdherent(adherent);
    }
  }

  public void removeAdherent(Adherent adherent) throws IOException {
    if (adherents.remove(adherent)) {
      DataHandler.removeAdherent(adherent);
    }
  }

  public void renewSubscription(Adherent adherent, Subscription subscription) throws IOException {
    adherent.renewMembership(subscription);
    DataHandler.updateAdherent(adherent);
  }

  public void cancelSubscription(Adherent adherent) throws IOException {
    adherent.cancelMembership();
    DataHandler.updateAdherent(adherent);
  }

  public Adherent getAdherentById(String id) {
    return getMemberById(adherents, id);
  }

  public void addToFormation(Adherent adherent, Formation formation) throws SubscriptionExceededException {
    if (adherent.isSubscriptionExpired()) {
      throw new SubscriptionExceededException("The subscription of " + adherent.getName() + " has expired");
    }
    formation.addBeneficiary(adherent);
  }

  public void printAdherents() {
    System.out.printf("%-10s | %s%n", "id", "name");
    for (Adherent adherent : adherents) {
      System.out.printf("%-10s | %s%n", adherent.getMembershipId(), adherent.getName());
    }
  }

//-----------------------------------------------------------------------------------------------------------
// Externals
  public void addExternal(ExternalParticipant external) {
    externals.add(external);
  }

  public void printExternals() {
    System.out.printf("%-10s | %s%n", "id card", "name");
    for (ExternalParticipant external : externals) {
      System.out.printf("%-10s | %s%n", external.getIdCardNumber(), external.getName());
    }
  }

//-----------------------------------------------------------------------------------------------------------
// Trainers
  public void addTrainer(Trainer trainer) {
    trainers.add(trainer);
  }

  public Trainer getTrainerById(String id) {
    return getMemberById(trainers, id);
  }

  public void printTrainers() {
    System.out.printf("%-10s | %s%n", "id", "name");
    for (Trainer trainer : trainers) {
      System.out.printf("%-10s | %s%n", trainer.getMembershipId(), trainer.getName());
    }
  }

//-----------------------------------------------------------------------------------------------------------
// Subscriptions
  public void addSubscription(Subscription subscription) {
    subscriptions.add(subscription);
  }

  public Subscription getSubscriptionByName(String name) {
    for (Subscription subscription : subscriptions) {
      if (subscription.getSubscriptionName().equals(name)) return subscription;
    }
    return null;
  }

  public void printSubscriptions() {
    System.out.printf("%-15s | %-10s | %s%n", "name", "fee (MAD)", "duration (months)");
    for (Subscription subscription : subscriptions) {
      System.out.printf("%-15s | %-10s | %s%n", subscription.getSubscriptionName(), subscription.getSubscriptionFee(), subscription.getSubscriptionDuration());
    }
  }

//-----------------------------------------------------------------------------------------------------------
// General functions
  private <T extends ClubMember> T getMemberById(Set<T> members, String id) {
    for (T member : members) {
      if (member.getMembershipId().equals(id)) return member;
    }
    return null;
  }

  public double clubIncome() {
    double income = Subscription.subscriptionsIncome;
    for (Tournament tournament : tournaments) {
      income += tournament.getTotalIncome();
    }
    return income;
  }

}
