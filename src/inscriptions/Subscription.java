package inscriptions;

import participants.Participant;
import people.Adherent;

public class Subscription implements Billable {
  private String subscriptionName;
  private double subscriptionFee;
  private int subscriptionDuration; // in months
  // subscribers count
  private static double subscriptionsIncome = 0.0; // in MAD

  public Subscription(String subscriptionName, double subscriptionFee, int subscriptionDuration) {
    this.subscriptionName = subscriptionName;
    this.subscriptionFee = subscriptionFee;
    this.subscriptionDuration = subscriptionDuration;
  }

  public String getSubscriptionName() {
    return subscriptionName;
  }

  public void setSubscriptionName(String subscriptionName) {
    this.subscriptionName = subscriptionName;
  }

  public double getSubscriptionFee() {
    return subscriptionFee;
  }

  public void setSubscriptionFee(double subscriptionFee) {
    this.subscriptionFee = subscriptionFee;
  }

  public int getSubscriptionDuration() {
    return this.subscriptionDuration;
  }

  public void setSubscriptionDuration(int subscriptionDuration) {
    this.subscriptionDuration = subscriptionDuration;
  }

  @Override
  public String toString() {
    return "Subscription{" +
            "Subscription Name='" + subscriptionName + '\'' +
            ", Subscription Price=" + subscriptionFee +
            "MAD , Subscription Duration=" + subscriptionDuration +
            " months}";
  }

  @Override
  public void register(Participant adherent){
    ((Adherent)adherent).setSubscription(this);
    subscriptionsIncome += this.getSubscriptionFee();
  }

  @Override 
  public double getTotalIncome(){
    return subscriptionsIncome;
  }

  @Override 
  public void cancelRegistration(Participant adherent){
    ((Adherent)adherent).setSubscription(null);
    ((Adherent) adherent).setSubscriptionStartDate(null);
  }
}
