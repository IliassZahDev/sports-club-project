package people;

import java.util.Date;

public class Adherent extends ClubMember {
	private Date subscriptionExpirationDate;
	private String subscriptionType;
	static int adherentCount = 0;
	
	public Adherent(String lastName, String firstName, String email, int lisenceCode, Date subscriptionExpirationDate, String subscriptionType) {
		super(lastName, firstName, email);
		this.subscriptionExpirationDate = subscriptionExpirationDate;
		this.subscriptionType = subscriptionType;
		super.setMembershipId(Integer.toString(++adherentCount));
		if(super.getMembershipId().length() < 5) {
			super.setMembershipId(String.format("%05d", adherentCount));
		}
		super.setMembershipId("ADH" + super.getMembershipId());
	}
	
	public int getLisenceCode() {
		return this.lisenceCode;
	}
		
	public String getSubscriptionExpirationDate() {
		return this.subscriptionExpirationDate.getDay() + "/" + this.subscriptionExpirationDate.getMonth() + "/" + this.subscriptionExpirationDate.getYear();
	}

	public String getSubscriptionType() {
		return subscriptionType;
	}

	public void setSubscriptionExpirationDate(Date subscriptionExpirationDate) {
		this.subscriptionExpirationDate = subscriptionExpirationDate;
	}
	
	public void setSubscriptionType(String subscriptionType) {
		this.subscriptionType = subscriptionType;
	}

	
}
