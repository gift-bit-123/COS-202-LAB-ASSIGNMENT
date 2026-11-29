//GIFT TANKO
//CIS/CSC/25/110
//TASK 5.7

/*
 * GuessingGame.java
 * 
 * This program plays a simple guessing game.
 */

import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int secret = (int) (Math.random() * 20) + 1;   
    
        int attempts = 0;

        System.out.println("I'm thinking of a number from 1 to 20.");

        while (true) {
            System.out.print("Your guess: ");
            int guess = in.nextInt();
            attempts++;

            if (guess < 1 || guess > 50) {
                System.out.println("Out of range — guess 1..20.");
                continue;   // don't count invalid guesses? — see note below
            }

            if (guess == secret) {
                System.out.println("Correct! You got it in " + attempts + " attempts.");
                break;
            } else if (guess > secret) {
                System.out.println("Too high");
            } else {
                System.out.println("Too low");
            }
        }
        in.close();
    }
}