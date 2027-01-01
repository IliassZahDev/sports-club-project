package people;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import sports.Sport;

public class Trainer extends ClubMember implements Member {
	Set<Sport> trainedSports = new HashSet<>();
	private int salary;
	private Date contractStartDate;
	private Date contractDuration;
  static int trainerCount;

	public Trainer(String lastName, String firstName, String email, Set<Sport> trainedSports, int salary) {
		super(lastName, firstName, email, "TRN", trainerCount++);
		this.trainedSports = trainedSports;
		this.salary = salary;
    this.contractStartDate = new Date();
	}
	
  public String getName() {
    return this.firstName + " " + this.lastName;
  }

  public int getSalary(){
    return this.salary;
  }

  public Date getContractStartDate() {
      return contractStartDate;
  }

  public Date getContractDuration() {
      return contractDuration;
  }

	@Override
	public void renewMembership(Object details) {// newSalary in MAD; extensionDuration in days
    // exceptions
		String[] parts =((String) details).split(";");
		int newSalary = Integer.parseInt(parts[0]);
		int extensionDurationInDays = Integer.parseInt(parts[1]);
		this.salary = newSalary;
		this.contractStartDate = new Date();
		this.contractDuration = new Date(this.contractStartDate.getTime() + extensionDurationInDays * 24L * 60 * 60 * 1000);
	}

	@Override 
	public void cancelMembership(){
		this.salary = 0;
		this.contractStartDate = null;
		this.contractDuration = null;
	}
	
}
