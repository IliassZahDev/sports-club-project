import java.util.HashSet;
import java.util.Set;
import people.Adherent;
import people.Trainer;
import sports.Sport;

public class Formation {

  String name;
  private Sport sport;
  private Set<Adherent> beneficiaries = new HashSet<>();
  Trainer coach;

  public Formation(String name, Sport sport) {
    this.sport = sport;
    this.name = name;
  }

  public Sport getSport() {
    return this.sport;
  }
  public void addBeneficiary(Adherent newBeneficiary) {
    beneficiaries.add(newBeneficiary);
  }
  public void removeBeneficiary(Adherent beneficiaryToRemove) {
    beneficiaries.remove(beneficiaryToRemove);
  }
  public Set<Adherent> getBeneficiaries() {
    return this.beneficiaries;
  }
}
