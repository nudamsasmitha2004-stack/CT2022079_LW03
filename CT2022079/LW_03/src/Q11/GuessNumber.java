package Q11;

import java.util.Scanner;
import java.util.Random;

public class GuessNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int randomNumber = rand.nextInt(100) + 1;

        int guess;

        System.out.println("Guess a number between 1 and 100");

        do {

            System.out.print("Enter your guess: ");
            guess = sc.nextInt();

            if (guess > randomNumber) {

                System.out.println("Lower");

            } else if (guess < randomNumber) {

                System.out.println("Higher");
            }

        } while (guess != randomNumber);

        System.out.println("Correct Number!");
    }
}