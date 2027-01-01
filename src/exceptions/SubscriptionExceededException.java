package exceptions;

public class SubscriptionExceededException extends Exception {
  public SubscriptionExceededException(String message) {
    super(message);
  }
}
