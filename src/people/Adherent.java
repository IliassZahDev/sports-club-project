package people;

import inscriptions.Subscription;
import java.util.Date;

public class Adherent extends ClubMember implements Member {
	private Subscription subscription;
	private Date subscriptionStartDate = new Date();
	
	public Adherent(String lastName, String firstName, String email, Subscription subscription) {
		super(lastName, firstName, email);
		this.subscription = subscription;
		super.setMembershipId(Integer.toString(++adherentCount));
		super.setMembershipId("ADH" + super.getMembershipId());
	}

	public Subscription getSubscription() {
		return subscription;
	}
	
	public void setSubscription(Subscription subscription) {
		this.subscription = subscription;
	}

	public Date getSubscriptionStartDate() {
		return subscriptionStartDate;
	}

	public void setSubscriptionStartDate(Date date){
		this.subscriptionStartDate=null;
	}

	@Override 
	public String getMemberName() {
		return this.getFirstName() + " " + this.getLastName();
	}

	@Override
	public String getMemberEmail() {
		return this.getEmail();
	}	

	@Override
	public void renewMembership(Object details) {// details : newSubscriptionType
		this.subscriptionStartDate = new Date();
		this.subscription = (Subscription) details; 
	}

	@Override
	public void cancelMembership() {
		this.subscription = null;
		this.subscriptionStartDate = null;
	}
	
}
