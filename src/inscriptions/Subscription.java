package inscriptions;

public class Subscription implements Billable {
  private final String subscriptionName;
  private final double subscriptionFee;
  private final int subscriptionDuration; // in months
  public int adherentCount = 0; 
  public static double subscriptionsIncome = 0.0; // in MAD

  public Subscription(String subscriptionName, double subscriptionFee, int subscriptionDuration) {
    this.subscriptionName = subscriptionName;
    this.subscriptionFee = subscriptionFee;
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
  public double getTotalIncome(){
    return subscriptionsIncome;
  }

  public String getSubscriptionName() {
      return subscriptionName;
  }

  public double getSubscriptionFee() {
      return subscriptionFee;
  }

  public int getSubscriptionDuration() {
      return subscriptionDuration;
  }
}
