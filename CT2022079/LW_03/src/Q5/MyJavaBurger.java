package Q5;

import java.util.Scanner;

public class MyJavaBurger {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double total = 0;
        String summary = "";

        char again = 'Y';

        while (again == 'Y' || again == 'y') {

            int category, item, qty;
            String itemName = "";
            double price = 0;

            System.out.println("\n---- MENU CATEGORIES ----");
            System.out.println("1. Entree");
            System.out.println("2. Side Dish");
            System.out.println("3. Drink");

            System.out.print("Enter category: ");
            category = sc.nextInt();

            if (category == 1) {
                System.out.println("1. Tofu Burger - $3.49");
                System.out.println("2. Cajun Chicken - $4.59");
                System.out.println("3. Buffalo Wings - $3.99");
                System.out.println("4. Rainbow Fillet - $2.99");
            }
            else if (category == 2) {
                System.out.println("1. Rice Cracker - $0.79");
                System.out.println("2. No-Salt Fries - $0.69");
                System.out.println("3. Zucchini - $1.09");
                System.out.println("4. Brown Rice - $0.59");
            }
            else if (category == 3) {
                System.out.println("1. Cafe Mocha - $1.99");
                System.out.println("2. Cafe Latte - $1.90");
                System.out.println("3. Espresso - $2.49");
                System.out.println("4. Oolong Tea - $0.99");
            }
            else {
                System.out.println("Invalid category");
                continue;
            }

            System.out.print("Enter item ID: ");
            item = sc.nextInt();

            if (category == 1 && item == 1) {
                itemName = "Tofu Burger";
                price = 3.49;
            }
            else if (category == 1 && item == 2) {
                itemName = "Cajun Chicken";
                price = 4.59;
            }
            else if (category == 1 && item == 3) {
                itemName = "Buffalo Wings";
                price = 3.99;
            }
            else if (category == 1 && item == 4) {
                itemName = "Rainbow Fillet";
                price = 2.99;
            }
            else if (category == 2 && item == 1) {
                itemName = "Rice Cracker";
                price = 0.79;
            }
            else if (category == 2 && item == 2) {
                itemName = "No-Salt Fries";
                price = 0.69;
            }
            else if (category == 2 && item == 3) {
                itemName = "Zucchini";
                price = 1.09;
            }
            else if (category == 2 && item == 4) {
                itemName = "Brown Rice";
                price = 0.59;
            }
            else if (category == 3 && item == 1) {
                itemName = "Cafe Mocha";
                price = 1.99;
            }
            else if (category == 3 && item == 2) {
                itemName = "Cafe Latte";
                price = 1.90;
            }
            else if (category == 3 && item == 3) {
                itemName = "Espresso";
                price = 2.49;
            }
            else if (category == 3 && item == 4) {
                itemName = "Oolong Tea";
                price = 0.99;
            }
            else {
                System.out.println("Invalid item ID");
                continue;
            }

            System.out.print("Enter quantity: ");
            qty = sc.nextInt();

            double subtotal = price * qty;
            total = total + subtotal;

            summary = summary + itemName + " | $" + price + " | " + qty + " | $" + subtotal + "\n";

            System.out.print("Order more? Y/N: ");
            again = sc.next().charAt(0);
        }

        System.out.println("\n---- ORDER SUMMARY ----");
        System.out.println("Item | Unit Price | Quantity | Subtotal");
        System.out.println(summary);
        System.out.println("Overall Total: $" + total);
    }
}