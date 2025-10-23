//Rachit Sanjel
// Rock, Paper, Scissors Game
//A game between a human player and the computer.

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean play_again = true;

        System.out.println("Welcome to Rock, Paper, Scissors!");
        System.out.println("Game is best of 3 rounds.");

        // Main loop for replay
        while (play_again) {
            int userScore = 0;
            int computerScore = 0;

            // Play 3 rounds
            for (int round = 1; round <= 3; round++) {
                System.out.println("\n--- Round " + round + " ---");
                System.out.print("Enter your choice (Rock, Paper, Scissors): ");
                String userInput = scanner.nextLine().trim().toLowerCase();

                // Computer choice: 0=rock, 1=paper, 2=scissors
                int compChoice = random.nextInt(3);
                String compMove = "";
                if (compChoice == 0)
                    compMove = "rock";
                else if (compChoice == 1)
                    compMove = "paper";
                else
                    compMove = "scissors";

                System.out.println("Computer chose: " + compMove);

                // Check the winner
                if (!userInput.equals("rock") && !userInput.equals("paper") && !userInput.equals("scissors")) {
                    // Invalid input
                    System.out.println("Invalid input! Computer wins this round.");
                    computerScore++;
                } else if (userInput.equals(compMove)) {
                    // Tie
                    System.out.println("It's a tie!");
                } else if ((userInput.equals("rock") && compMove.equals("scissors")) ||
                        (userInput.equals("paper") && compMove.equals("rock")) ||
                        (userInput.equals("scissors") && compMove.equals("paper"))) {
                    // User wins
                    System.out.println("You win this round!");
                    userScore++;
                } else {
                    // Computer wins
                    System.out.println("Computer wins this round!");
                    computerScore++;
                }

                System.out.println("Score: You " + userScore + " - " + computerScore + " Computer");
            }

            //final result
            System.out.println("\n--- Game Over ---");
            if (userScore > computerScore) {
                System.out.println("Congratulations! You are the overall winner!");
            } else if (computerScore > userScore) {
                System.out.println("Computer is the overall winner!");
            } else {
                System.out.println("It's a tie game!");
            }

            System.out.print("Do you want to play again? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();
            if (!response.equals("yes")) {
                play_again = false;
                System.out.println("Thanks for playing!");
            }
        }

        scanner.close();
    }
}
