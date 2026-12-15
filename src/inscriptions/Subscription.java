package inscriptions;

import participants.Participant;

public class Subscription implements Billable {
  String subscriptionName;
  public double subscriptionFee;
  int subscriptionDuration; // in months
  // subscribers count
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

  @Override
  public double getBill(Participant participant, double subscriptionFee, int reductionPercentage) {
    return subscriptionFee;
  }
}
