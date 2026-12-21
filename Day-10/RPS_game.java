import java.util.*;

public class RPS_game {

    String getcomputerChoice() {
        Random r = new Random();
        String[] choice = {"Rock", "Paper", "Scissor"};
        int computerchoice = r.nextInt(3);
        return choice[computerchoice];
    }

    String displaychoice() {
        System.out.println("Your choices are....");
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissor");
        Scanner sc = new Scanner(System.in);
        String yourchoice = sc.nextLine();
        sc.close();
        return yourchoice;
    }

    String startgame(String userChoice, String computerChoice) {
        if (userChoice.equalsIgnoreCase(computerChoice)) {
            return "It's a Tie!";
        } 
        else if ((userChoice.equalsIgnoreCase("Rock") && computerChoice.equals("Scissor")) ||
                 (userChoice.equalsIgnoreCase("Paper") && computerChoice.equals("Rock")) ||
                 (userChoice.equalsIgnoreCase("Scissor") && computerChoice.equals("Paper"))) {
            return "You Win!";
        } 
        else if (userChoice.equalsIgnoreCase("Rock") && computerChoice.equalsIgnoreCase("paper") ||
                 userChoice.equalsIgnoreCase("Paper") && computerChoice.equalsIgnoreCase("Scissor")||
                 userChoice.equalsIgnoreCase("Scissor") && computerChoice.equalsIgnoreCase("Rock")) {
            return "Computer Wins!";
        } 
        else {
            return "Invalid choice! Please type Rock, Paper, or Scissor.";
        }
    }

    public static void main(String[] args) {
        RPS_game a1 = new RPS_game();
        
        String userChoice = a1.displaychoice();
        String computerChoice = a1.getcomputerChoice();
        
        System.out.println("Computer chose: " + computerChoice);
        
        String gameResult = a1.startgame(userChoice, computerChoice);
        System.out.println(gameResult);
    }
}
