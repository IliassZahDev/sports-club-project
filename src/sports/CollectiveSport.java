package sports;

public class CollectiveSport extends Sport {
	private final int minPlayers;
	private final int maxPlayers;
	
	public CollectiveSport(String name, int minPlayers, int maxPlayers) {
		super(name);
		this.minPlayers = minPlayers;
		this.maxPlayers = maxPlayers;
	}

	public int getMinPlayers() {
		return minPlayers;
	}
	public int getMaxPlayers() {
		return maxPlayers;
	}

	@Override
	public String toString() {
		return super.toString() + " | collective sport | number of players per team : between " + this.maxPlayers + " and " + this.maxPlayers;
	}
  @Override
  public boolean isIndividual() {
    return false;
  }
}
