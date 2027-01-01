package data;

import inscriptions.Subscription;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Set;
import people.Adherent;

public class DataHandler {
  static String path = "data/adherents";
  static SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

  public static void addAdherent(Adherent adherent) throws IOException {
    String line = adherent.getMembershipId() + ";" + adherent.getFirstName() + ";" + adherent.getLastName()
        + ";" + adherent.getEmail() + ";" + adherent.subscription.getSubscriptionName()
        + ";" + dateFormat.format(adherent.getSubscriptionStartDate());
    try (FileWriter out = new FileWriter(path, true)) {
        out.write(line + "\n");
    }
  }

  public static void getAdherents(Set<Adherent> adherents, Set<Subscription> subscriptions) throws IOException, ParseException {
    try (BufferedReader in = new BufferedReader(new FileReader(path))) {
      in.readLine();
      String line = in.readLine();

      while (line != null) {
        String[] values = line.split(";");
        Subscription adherentSubscription = null;

        for (Subscription subscription : subscriptions) {
          if (subscription.getSubscriptionName().equals(values[4])) adherentSubscription = subscription;
        }

        Date startDate = dateFormat.parse(values[5]);
        adherents.add(new Adherent(values[0], values[2], values[1], values[3], adherentSubscription, startDate));
        line = in.readLine();
      }
    }
  }
}
