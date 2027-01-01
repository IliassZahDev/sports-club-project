import inscriptions.Subscription;
import java.util.HashSet;
import java.util.Scanner;
import people.ExternalParticipant;
import people.Trainer;

public class Main {
  static Club club;
  static Scanner sc = new Scanner(System.in);

  public static void main(String[] args) throws Exception {
    club = new Club("ASEDS club");
    int option;

    do {
      clearScreen();
      System.out.println("--- Welcome to our sports club! ---");
      System.out.println();
      System.out.println("  1. People"); // Adam
      System.out.println("  2. Sports"); // Iliass
      System.out.println("  3. Tournaments"); // Iliass
      System.out.println("  4. Subscriptions"); // Adam
      System.out.println("  5. Formations"); // Adam
      System.out.println("  0. Exit"); // Iliass
      System.out.println();
      System.out.print("[Main] Choice: ");
      option = sc.nextInt();

      while (option < 0 || option > 5) {
        System.out.print("Wrong option, try again: ");
        option = sc.nextInt();
      }

      switch (option) {
        case 1:
          people();
          break;
        case 2:
        
          break;
        case 4:
          subscriptions();
          break;
        case 5:
          formations();
          break;
        default:
          break;
      }
    } while (option != 0);

    sc.close();
    
  }

  public static void people() {
    int option;

    do {
      clearScreen();
      System.out.println("--- People ---");
      System.out.println();
      System.out.println("  1. Adherent");
      System.out.println("  2. External");
      System.out.println("  3. Trainer");
      System.out.println("  0. Back");
      System.out.println();
      System.out.print("[People] Choice: ");
      option = sc.nextInt();

      while (option < 0 || option > 3) {
        System.out.print("Wrong option, try again: ");
        option = sc.nextInt();
      }

      switch (option) {
        case 1:
          adherent();
          break;
        case 2:
          external();
          break;
        case 3:
          trainer();
          break;
        default:
          break;
      }
    } while (option != 0);
  }

  public static void adherent() {
    int option;

    clearScreen();
    System.out.println("--- People > Adherents ---");
    System.out.println();
    System.out.println("  1. Print adherents");
    System.out.println("  2. Add adherent");
    System.out.println("  0. Back");
    System.out.println();
    System.out.print("[Adherents] Choice: ");
    option = sc.nextInt();

    while (option < 0 || option > 2) {
      System.out.print("Wrong option, try again: ");
      option = sc.nextInt();
    }

    switch (option) {
      case 1:
        
        break;
      case 2:
        
        break;
      default:
        break;
    }
  }

  public static void external() {
    int option;

    do {
      clearScreen();
      System.out.println("--- People > Externals ---");
      System.out.println();
      System.out.println("  1. Print externals");
      System.out.println("  2. Add external");
      System.out.println("  0. Back");
      System.out.println();
      System.out.print("[Externals] Choice: ");
      option = sc.nextInt();

      while (option < 0 || option > 2) {
        System.out.print("Wrong option, try again: ");
        option = sc.nextInt();
      }

      switch (option) {
        case 1:
          clearScreen();
          System.out.println("--- People > Externals > List ---");
          System.out.println();
          club.printExternals();
          pause();
          break;
        case 2:
          clearScreen();
          System.out.println("--- People > Externals > Add ---");
          System.out.println();
          sc.nextLine();
          System.out.print("Last name: ");
          String lastName = sc.nextLine();
          System.out.print("First name: ");
          String firstName = sc.nextLine();
          System.out.print("Email: ");
          String email = sc.nextLine();
          System.out.print("Origin club: ");
          String originClub = sc.nextLine();
          System.out.print("Id card number: ");
          int idCardNumber = sc.nextInt();

          club.addExternal(new ExternalParticipant(lastName, firstName, email, idCardNumber, originClub));
          System.out.println();
          System.out.println("External added");
          pause();
          break;
        default:
          break;
      }
    } while (option != 0);
  }

  public static void trainer() {
    int option;

    do {
      clearScreen();
      System.out.println("--- People > Trainers ---");
      System.out.println();
      System.out.println("  1. Print trainers");
      System.out.println("  2. Add trainer");
      System.out.println("  0. Back");
      System.out.println();
      System.out.print("[Trainers] Choice: ");
      option = sc.nextInt();

      while (option < 0 || option > 2) {
        System.out.print("Wrong option, try again: ");
        option = sc.nextInt();
      }

      switch (option) {
        case 1:
          clearScreen();
          System.out.println("--- People > Trainers > List ---");
          System.out.println();
          club.printTrainers();
          pause();
          break;
        case 2:
          clearScreen();
          System.out.println("--- People > Trainers > Add ---");
          System.out.println();
          sc.nextLine();
          System.out.print("Last name: ");
          String lastName = sc.nextLine();
          System.out.print("First name: ");
          String firstName = sc.nextLine();
          System.out.print("Email: ");
          String email = sc.nextLine();
          System.out.print("Salary (in MAD): ");
          int salary = sc.nextInt();

          club.addTrainer(new Trainer(lastName, firstName, email, new HashSet<>(), salary));
          System.out.println();
          System.out.println("Trainer added");
          pause();
          break;
        default:
          break;
      }
    } while (option != 0);
  }

  public static void subscriptions() {
    int option;

    do {
      clearScreen();
      System.out.println("--- Subscriptions ---");
      System.out.println();
      System.out.println("  1. Print subscriptions");
      System.out.println("  2. Add subscription");
      System.out.println("  0. Back");
      System.out.println();
      System.out.print("[Subscriptions] Choice: ");
      option = sc.nextInt();

      while (option < 0 || option > 2) {
        System.out.print("Wrong option, try again: ");
        option = sc.nextInt();
      }

      switch (option) {
        case 1:
          clearScreen();
          System.out.println("--- Subscriptions > List ---");
          System.out.println();
          club.printSubscriptions();
          pause();
          break;
        case 2:
          clearScreen();
          System.out.println("--- Subscriptions > Add ---");
          System.out.println();
          sc.nextLine();
          System.out.print("Name: ");
          String name = sc.nextLine();
          System.out.print("Fee (in MAD): ");
          double fee = sc.nextDouble();
          System.out.print("Duration (in months): ");
          int duration = sc.nextInt();

          club.addSubscription(new Subscription(name, fee, duration));
          System.out.println();
          System.out.println("Subscription added");
          pause();
          break;
        default:
          break;
      }
    } while (option != 0);
  }

  public static void formations() {
    int option;

    do {
      clearScreen();
      System.out.println("--- Formations ---");
      System.out.println();
      System.out.println("  1. Add adherent to formation");
      System.out.println("  0. Back");
      System.out.println();
      System.out.print("[Formations] Choice: ");
      option = sc.nextInt();

      while (option < 0 || option > 1) {
        System.out.print("Wrong option, try again: ");
        option = sc.nextInt();
      }

      switch (option) {
        case 1:

          break;
        default:
          break;
      }
    } while (option != 0);
  }

  public static void clearScreen() {
    System.out.print("\033[H\033[2J\033[3J");
    System.out.flush();
    System.out.println();
  }

  public static void pause() {
    System.out.println();
    System.out.print("Press Enter to continue...");
    sc.nextLine();
    sc.nextLine();
  }
}
