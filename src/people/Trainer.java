package people;

import java.util.HashSet;
import java.util.Set;
import sports.Sport;

public class Trainer extends ClubMember {
	private Set<Sport> trainedSports = new HashSet<>();
	static int trainerCount = 0;

    public Trainer(String lastName, String firstName, String email, Set<Sport> trainedSports) {
        super(lastName, firstName, email);
        this.trainedSports = trainedSports;
				super.setMembershipId(Integer.toString(++trainerCount));
				if(super.getMembershipId().length() < 5) {
					super.setMembershipId(String.format("%05d", trainerCount));
				}
				super.setMembershipId("TRN" + super.getMembershipId());
    }

		public Set<Sport> getTrainedSports() {
				return trainedSports;
		}

		public void setTrainedSports(Set<Sport> trainedSports) {
				this.trainedSports = trainedSports;
		}
}
