package people;

public interface Member {
  String getMemberName();
  String getMemberEmail();
  void renewMembership(Object details);
  void cancelMembership();
}
