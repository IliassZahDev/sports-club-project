package people;

import inscriptions.Subscription;
import inscriptions.Tournament;
import java.util.Calendar;
import java.util.Date;
import participants.IndividualParticipant;

public class Adherent extends ClubMember implements Member<Subscription>, IndividualParticipant {
	public Subscription subscription;
	public Date subscriptionStartDate;
  static int adherentCount;
	
	public Adherent(String lastName, String firstName, String email, Subscription subscription) {
		super(lastName, firstName, email, "ADH", adherentCount++);
		this.subscription = subscription;
    Subscription.subscriptionsIncome += this.subscription.getSubscriptionFee();
    this.subscriptionStartDate = new Date();
	}

  public Adherent(String id, String lastName, String firstName, String email, Subscription subscription, Date subscriptionStartDate) {
    super(lastName, firstName, email, "ADH", Integer.parseInt(id.substring(3)));
    this.subscription = subscription;
    this.subscriptionStartDate = subscriptionStartDate;
    if (subscription != null) Subscription.subscriptionsIncome += subscription.getSubscriptionFee();
    adherentCount = Math.max(adherentCount, this.hashCode() + 1);
  }

	public Date getSubscriptionStartDate() {
		return subscriptionStartDate;
	}

  public boolean isSubscriptionExpired() {
    if (this.subscription == null) return true;

    Calendar endDate = Calendar.getInstance();
    endDate.setTime(this.subscriptionStartDate);
    endDate.add(Calendar.MONTH, this.subscription.getSubscriptionDuration());
    return new Date().after(endDate.getTime());
  }

	@Override
	public void renewMembership(Subscription subscription) {// details : newSubscriptionType
    if (subscription == null) return;

    // Add excpetion : already has subscription
		this.subscriptionStartDate = new Date();
		this.subscription = subscription; 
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
