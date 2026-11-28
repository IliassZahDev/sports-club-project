package inscriptions;

public interface Billable {
  
  void register(Participant participant); 
  double getRegistrationFee();
  void setRegistrationFee(double registrationFee);
  double getTotalIncome();
}
