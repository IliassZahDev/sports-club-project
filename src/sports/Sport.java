package sports;

public abstract class Sport {
  private final int id;
	private final String name;
  static int currentCode;

	public Sport(String name) {
		this.name = name;
    this.id = ++currentCode;
	}
	
	public String getName() {
		return name;
	}

  public int getID() {
    return id;
  }
	
	@Override
	public String toString() {
    return this.name;
	}
  @Override
  public boolean equals(Object obj) {
    if (obj == null) return false;
    if (!(obj instanceof Sport)) return false;

    Sport sport = (Sport) obj;
    return this.name.equals(sport.name);
  }
  @Override
  public int hashCode() {
    return this.id;
  }

  public abstract boolean isIndividual();
}
