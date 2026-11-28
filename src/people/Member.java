package people;

public interface Member {
  String getMemberName();
  String getMemberEmail();
  void renewMembership(String details);
  void cancelMembership();
}
