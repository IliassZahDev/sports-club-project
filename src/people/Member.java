package people;

public interface Member<T> {
  void renewMembership(T details);
  void cancelMembership();
}
