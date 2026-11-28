package inscriptions;

public interface Billable {
  void register(Participant participant);
  void cancelRegistration(Participant participant);
  double getTotalIncome();
}
