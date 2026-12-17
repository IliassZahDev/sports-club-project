package people;

import inscriptions.Subscription;
import inscriptions.Tournament;
import java.util.Date;
import participants.IndividualParticipant;

public class Adherent extends ClubMember implements Member, IndividualParticipant {
	public Subscription subscription;
	public Date subscriptionStartDate;
  static int adherentCount;
	
	public Adherent(String lastName, String firstName, String email, Subscription subscription) {
		super(lastName, firstName, email, "ADH", adherentCount++);
		this.subscription = subscription;
    this.subscriptionStartDate = new Date();
	}

	public Date getSubscriptionStartDate() {
		return subscriptionStartDate;
	}

	@Override
	public void renewMembership(Object details) {// details : newSubscriptionType
    if (!(details instanceof Subscription)) return;

    // Add excpetion : already has subscription
		this.subscriptionStartDate = new Date();
		this.subscription = (Subscription) details; 
    Subscription.subscriptionsIncome += this.subscription.getSubscriptionFee();
	}

	@Override
	public void cancelMembership() {
		this.subscription = null;
		this.subscriptionStartDate = null;
	}

  @Override
  public boolean equals(Object obj) {
    if (obj == null) return false;
    if (!(obj instanceof Adherent)) return false;

    Adherent Adherent = (Adherent) obj;
    return this.hashCode() == Adherent.hashCode();
  }
  
  @Override
  public int hashCode() {
    return Integer.parseInt(this.getMembershipId().substring(3));
  }

  @Override
  public int getDiscount() {
    return 40;
  }

  @Override
  public boolean isExternal() {
    return false;
  }

  @Override
  public String getName() {
    return this.firstName + " " + this.lastName;
  }

  public void setSubscription(Subscription subscription) {
    this.subscription = subscription;
    Subscription.subscriptionsIncome += subscription.getSubscriptionFee();
    subscription.adherentCount++;
  }

  @Override
  public void addToTournament(Tournament t) {
      if(t.getSport().isIndividual() && t.isOpenForRegistration()){
        t.register(this);
      }
  }

  @Override
  public void RemoveFromTournament(Tournament t) {
    if(!t.isOpenForRegistration()) return;
    t.cancelRegistration(this);
  }
}
