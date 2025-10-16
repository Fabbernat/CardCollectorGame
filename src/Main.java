import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

  public static void log(String message){
    System.out.print(message + ' ');
  }

  public static void reportCards(ArrayList<Integer> cards){
    for (int i = 1; i <= cards.size(); i++) {
      Integer count = cards.get(i - 1);
      if (count > 0) log("**" + i + "**: " + count.toString() + ',');
    }
  }

  static ArrayList<Integer> cards = new ArrayList<>(Collections.nCopies(200, 0));
  static String farewellMessage = "Goodbye!";

  public static void main(String[] args) {
    Random random = new Random();
    Scanner scanner = new Scanner(System.in);
    log("CardCollector CLI started. Type Enter or any key to get 5 random cards. \n Type 'exit' or 'quit' to quit.\"");
    int turn = 0;
    while (true) {
      ++turn;
      log("\n> ");
      String input = scanner.nextLine();
      if ("exit".equals(input) || "quit".equals(input)) {
        log(farewellMessage);
        break;
      } else {
        StringBuilder fiveCards = new StringBuilder(turn + "th received cards:");
        for (int i = 0; i < 5; i++) {
        int index = (random.nextInt(1, 200 + 1));
          fiveCards.append(' ').append(index);
          cards.set(index - 1, cards.get(index - 1) + 1);
        }

        log(fiveCards.toString() + '\n');
        reportCards(cards);
      }
    }

    log("Press any key to exit...");
    scanner.nextLine();
  }
}