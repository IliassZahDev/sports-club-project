package inscriptions;

import participants.Participant;

public interface Billable {
  double getTotalIncome();
  double getBill(Participant participant, double fee, int reductionPercentage);
}
