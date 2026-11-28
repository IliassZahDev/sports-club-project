package inscriptions;

public class Subscription implements Billable {
  private String subscriptionName;
  private double subscriptionPrice;
  private int subscriptionDuration; // in months
  private static double subscriptionsIncome = 0.0; // in MAD

  public Subscription(String subscriptionName, double subscriptionPrice, int subscriptionDuration) {
    this.subscriptionName = subscriptionName;
    this.subscriptionPrice = subscriptionPrice;
    this.subscriptionDuration = subscriptionDuration;
  }

  public String getSubscriptionName() {
    return subscriptionName;
  }

  public double getSubscriptionPrice() {
    return subscriptionPrice;
  }

  public int getSubscriptionDuration() {
    return subscriptionDuration;
  }

  public void setSubscriptionName(String subscriptionName) {
    this.subscriptionName = subscriptionName;
  }

  public void setSubscriptionPrice(double subscriptionPrice) {
    this.subscriptionPrice = subscriptionPrice;
  }

  public void setSubscriptionDuration(int subscriptionDuration) {
    this.subscriptionDuration = subscriptionDuration;
  }

  @Override
  public String toString() {
    return "Subscription{" +
            "Subscription Name='" + subscriptionName + '\'' +
            ", Subscription Price=" + subscriptionPrice +
            "MAD , Subscription Duration=" + subscriptionDuration +
            " months}";
  }
}
