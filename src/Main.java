import java.util.Scanner;

public class Main {
  static Club club = new Club("ASEDS club");
  static Scanner sc = new Scanner(System.in);

  public static void main(String[] args) throws Exception {

    int option;

    System.out.println("Welcome to our sports club!");
    System.out.println("Choose an option from 1 to ...");
    System.out.println("1. People"); // Adam
    System.out.println("2. Sports"); // Iliass
    System.out.println("3. Tournaments"); // Iliass
    System.out.println("4. Subscriptions"); // Adam
    System.out.println("5. Formations"); // Adam
    System.out.println("0. Exit"); // Iliass

    option = sc.nextInt();

    while (option < 0 || option > 2) {
      System.out.println("Wrong option, try again");
      option = sc.nextInt();
    }

    switch (option) {
      case 1:
        people();
        break;
      case 2:
        
        break;
      default:
        break;
    }

    sc.close();
    
  }

  public static void people() {
    int option;

    System.out.println("People section");
    System.out.println("Choose an option from 1 to ...");
    System.out.println("1. Adherent");
    System.out.println("2. External");
    System.out.println("0. back");

    option = sc.nextInt();

    while (option < 0 || option > 2) {
      System.out.println("Wrong option, try again");
      option = sc.nextInt();
    }

    switch (option) {
      case 1:
        adherent();
        break;
      case 2:
        
        break;
      default:
        break;
    }
  }

  public static void adherent() {
    int option;

    System.out.println("Adherent section");
    System.out.println("Choose an option from 1 to ...");
    System.out.println("1. Print adherents");
    System.out.println("2. Add adherent");
    System.out.println("0. back");

    option = sc.nextInt();

    while (option < 0 || option > 2) {
      System.out.println("Wrong option, try again");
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
}
