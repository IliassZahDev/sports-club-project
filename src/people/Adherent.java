package people;

import java.util.Date;

public class Adherent extends Person {
	private int lisenceCode;
	private Date subscriptionExpirationDate;
	private String subscriptionType;
	static int lisenceCodeCounter = 0;
	
	public Adherent(String lastName, String firstName, String email, int lisenceCode, Date subscriptionExpirationDate, String subscriptionType) {
		super(lastName, firstName, email);
		this.lisenceCode = ++lisenceCodeCounter;
		this.subscriptionExpirationDate = subscriptionExpirationDate;
		this.subscriptionType = subscriptionType;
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
