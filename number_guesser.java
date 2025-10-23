import java.util.Scanner;
import java.util.Random;
public class number_guesser {
    public static final int RNGE = 100;
    public static void main(String[] args) {
        // creatte a scanner and random objects to read input and generate random numbers
        Scanner keyboard =new Scanner(System.in);
        Random random =new Random ();
        
        //Generate random number
        int number_to_guess=random.nextInt(RNGE)+1;
        
        // Variable to hold user guess
        int guess =-1;

        //counter how many times the user can guess
        int attempts=0;

        //welcome message
        System.out.println("Welcome to the number guessing game");
        System.out.println("I have chose a number betwn 1 and 100");
        System.out.println("Can you guess what the number is ");
        
        while (guess != number_to_guess)
      {

        System.out.println("Enter your guess");

        //read the user input
        guess=keyboard.nextInt();

        //if statement to check guess is too low, too high or correct
        if (guess<number_to_guess)
        {
            System.out.println("Too low Try again");

        }
        else if (guess> number_to_guess)
        {
            System.out.println("Too high Try again");

        }
        else{
            System.out.println("You guessed the number");
            System.out.println("it took you "+ attempts+ "attempts");
        }

      }
    }

}
