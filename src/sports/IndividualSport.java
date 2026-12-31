package sports;

public class IndividualSport extends Sport {
	private final boolean requiresOpponent;
	
	public IndividualSport(String name, boolean requiresOpponent) {
		super(name);
		this.requiresOpponent = requiresOpponent;
	}
	
	public boolean requiresOpponent() {
		return requiresOpponent;
	}

	@Override
	public String toString() {
    return super.toString() + " | individual sport | " + (this.requiresOpponent ? "requires": "does not require") + " an opponent";
	}
  @Override
  public boolean isIndividual() {
    return true;
  }
}
