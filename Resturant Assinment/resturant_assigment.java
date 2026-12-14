package Hospital;


import java.util.ArrayList;
import java.util.Scanner;

public class resturant_assigment {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<String> orders = new ArrayList<>();

        int choice = 0;

        while (choice != 5) {

            System.out.println("\n===== RESTAURANT ORDER SYSTEM =====");
            System.out.println("1. Add Order");
            System.out.println("2. Display Orders");
            System.out.println("3. Search Order");
            System.out.println("4. Count Orders");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {

                System.out.print("Enter Order ID: ");
                String id = input.nextLine();

                System.out.print("Enter Customer Name: ");
                String name = input.nextLine();

                System.out.print("Enter Food Name: ");
                String food = input.nextLine();

                System.out.print("Enter Price: ");
                String price = input.nextLine();

                String order = id + " - " + name + " - "
                        + food + " - $" + price;

                orders.add(order);

                System.out.println("Order Added Successfully!");

            }

            else if (choice == 2) {

                if (orders.isEmpty()) {
                    System.out.println("No Orders Available.");
                }

                else {
                    System.out.println("\nAll Orders:");

                    for (String order : orders) {
                        System.out.println(order);
                    }
                }

            }


            else if (choice == 3) {

                System.out.print("Enter Order ID to Search: ");
                String searchID = input.nextLine();

                boolean found = false;

                for (String order : orders) {

                    if (order.startsWith(searchID + " - ")) {

                        System.out.println("Order Found!");
                        System.out.println(order);

                        found = true;
                    }
                }

                if (found == false) {
                    System.out.println("Order Not Found!");
                }

            }

            else if (choice == 4) {

                System.out.println("Total Orders: " + orders.size());

            }

            else if (choice == 5) {

                System.out.println("Thank You! Goodbye.");

            }

            else {

                System.out.println("Invalid Choice!");

            }
        }

        input.close();

    }
}