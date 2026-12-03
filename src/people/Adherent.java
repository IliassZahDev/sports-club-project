package people;

import inscriptions.Subscription;
import java.util.Date;

public class Adherent extends ClubMember implements Member {
	Subscription subscription;
	private Date subscriptionStartDate;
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
	}

	@Override
	public void cancelMembership() {
		this.subscription = null;
		this.subscriptionStartDate = null;
	}
	
}
