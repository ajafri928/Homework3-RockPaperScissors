//Written by Abaan Jafri
import java.util.Scanner;
import java.util.Random;

public class Homework3 {
  public static void main(String[] args) {
    Scanner key = new Scanner(System.in);
    Random r = new Random();
    boolean again = true;

    System.out.println("Let's play rock, paper, scissors!");
    
    while (again) {
      int p = 0; //player
      int c = 0; //computer

      for (int i = 1; i <= 3; i++) {
        System.out.print("Enter rock, paper, or scissors: ");
        String player = key.nextLine().toLowerCase();

        int n = r.nextInt(3);
        String comp;
        if (n == 0) comp = "rock";
        else if (n == 1) comp = "paper";
        else comp = "scissors";

        boolean valid = player.equals("rock") || player.equals("paper") || player.equals("scissors");

        if (valid) {
          if (player.equals(comp)) {
            System.out.println("computer: " + comp + "  draw");
          } else if (player.equals("rock") && comp.equals("scissors")) {
            p++;
            System.out.println("computer: " + comp + "  you +1");
          } else if (player.equals("paper") && comp.equals("rock")) {
            p++;
            System.out.println("computer: " + comp + "  you +1");
          } else if (player.equals("scissors") && comp.equals("paper")) {
            p++;
            System.out.println("computer: " + comp + "  you +1");
          } else {
            c++;
            System.out.println("computer: " + comp + "  computer +1");
          }
        } else {
          c++;
          System.out.println("computer: " + comp + "  invalid input, computer +1");
        }
      }

      System.out.println("final: you " + p + " - " + c + " computer");

      if (p > c) {
        System.out.println("you win");
      } else if (c > p) {
        System.out.println("computer wins");
      } else {
        System.out.println("tie");
      }

      System.out.print("again (type yes to continue): ");
      String ans = key.nextLine();
      if (ans.equalsIgnoreCase("yes")) {
        again = true;
      } else {
        again = false;
      }
    }
  }
}
