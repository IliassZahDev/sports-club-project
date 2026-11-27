package people;

import java.util.HashSet;
import java.util.Set;

import sports.Sport;

public class Trainer extends Person {
	private Set<Sport> trainedSports = new HashSet<>();

    public Trainer(String lastName, String firstName, String email, Set<Sport> trainedSports) {
        super(lastName, firstName, email);
        this.trainedSports = trainedSports;
    }

		public Set<Sport> getTrainedSports() {
				return trainedSports;
		}

		public void setTrainedSports(Set<Sport> trainedSports) {
				this.trainedSports = trainedSports;
		}
}
