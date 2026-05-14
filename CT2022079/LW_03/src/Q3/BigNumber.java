package Q3;

import java.util.Scanner;

public class BigNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter power of 10: ");
        int num = sc.nextInt();

        switch (num) {

            case 6:
                System.out.println("Million");
                break;

            case 9:
                System.out.println("Billion");
                break;

            case 12:
                System.out.println("Trillion");
                break;

            case 15:
                System.out.println("Quadrillion");
                break;

            case 18:
                System.out.println("Quintillion");
                break;

            case 21:
                System.out.println("Sextillion");
                break;

            case 30:
                System.out.println("Nonillion");
                break;

            case 100:
                System.out.println("Googol");
                break;

            default:
                System.out.println("No corresponding word");
        }
    }
}