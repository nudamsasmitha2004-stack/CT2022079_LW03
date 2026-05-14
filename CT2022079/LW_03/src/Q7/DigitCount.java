package Q7;

import java.util.Scanner;

public class DigitCount {

    // Method to count digits
    public static int countDigits(int num) {

        int count = 0;

        while (num != 0) {
            num = num / 10;
            count++;
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number;

        while (true) {

            System.out.print("Enter a number: ");
            number = sc.nextInt();

            // Stop if negative
            if (number < 0) {
                break;
            }

            int digits = countDigits(number);

            System.out.println("Number of digits: " + digits);
        }

        System.out.println("Program Ended");
    }
}