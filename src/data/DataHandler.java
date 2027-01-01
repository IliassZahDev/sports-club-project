package data;

import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import people.Adherent;

public class DataHandler {
  static String path = "data/adherents";
  static SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

  public static void addAdherent(Adherent adherent) throws IOException {
    String line = adherent.getMembershipId() + ";" + adherent.getFirstName() + ";" + adherent.getLastName()
        + ";" + adherent.getEmail() + ";" + adherent.subscription.getSubscriptionName()
        + ";" + dateFormat.format(adherent.getSubscriptionStartDate());
    try (FileWriter out = new FileWriter(path)) {
        out.write(line + "\n");
    }
  }
}
