package people;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import sports.Sport;

public class Trainer extends ClubMember implements Member {
	private Set<Sport> trainedSports = new HashSet<>();
	private int salary;
	private Date contractStartDate = new Date();
	private Date contractDuration;

	public Trainer(String lastName, String firstName, String email, Set<Sport> trainedSports, int salary) {
		super(lastName, firstName, email);
		this.trainedSports = trainedSports;
		this.salary = salary;
		super.setMembershipId(Integer.toString(++trainerCount));
		if(super.getMembershipId().length() < 5) {
			super.setMembershipId(String.format("%05d", trainerCount));
		}
		super.setMembershipId("TRN" + super.getMembershipId());
	}
	
	public Set<Sport> getTrainedSports() {
		return trainedSports;
	}
	
	public int getSalary() {
		return salary;
	}
	
		public Date getContractStartDate() {
				return contractStartDate;
		}
	
		public Date getContractDuration() {
				return contractDuration;
		}
	
	public void setTrainedSports(Set<Sport> trainedSports) {
		this.trainedSports = trainedSports;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	@Override
	public String getMemberName() {
		return this.getFirstName() + " " + this.getLastName();
	}

	@Override
	public String getMemberEmail() {
		return this.getEmail();
	}

	@Override
	public void renewMembership(Object details) {// newSalary in MAD; extensionDuration in days
		String[] parts =((String) details).split(";");
		int newSalary = Integer.parseInt(parts[0]);
		int extensionDurationInDays = Integer.parseInt(parts[1]);
		this.salary = newSalary;
		this.contractStartDate = new Date();
		this.contractDuration = new Date(this.contractStartDate.getTime() + extensionDurationInDays * 24 * 60 * 60 * 1000);
	}

	@Override 
	public void cancelMembership(){
		this.setSalary(0);
		this.contractStartDate = null;
		this.contractDuration = null;
	}
	
}
