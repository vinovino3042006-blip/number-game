package game;

import java.util.Random;
import java.util.Scanner;

public class gusseservalet {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Are you ready for the game?");
        String choice = sc.nextLine();

        if (choice.equalsIgnoreCase("yes")) {

            int randomNumber = rand.nextInt(1-10) + 1;
            int attempt = 0;
            int maxAttempt = 3;

            System.out.println("Guess the number between 1 to 10 and entered");

            while (attempt < maxAttempt) {
                int guess = sc.nextInt();
                attempt++;

                if (guess == randomNumber) {
                    System.out.println("🎉 You Win!");
                    break;
                } 
                else {
                    System.out.println("Wrong guess");
                }

                if (attempt == maxAttempt) {
                    System.out.println("You lose, better luck next game");
                    System.out.println("Correct number was: " + randomNumber);
                }
            }

        } else {
            System.out.println("Game not started");
        }

        sc.close();
    }
}