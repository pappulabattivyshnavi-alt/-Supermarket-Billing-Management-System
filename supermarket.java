
import java.util.ArrayList;
import java.util.Scanner;

class Product {
    int id;
    String name;
    double price;
    int quantity;

    Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double getTotal() {
        return price * quantity;
    }

    void display() {
        System.out.println(id + " | " + name + " | Rs."
                + price + " | Qty: " + quantity);
    }
}

public class SupermarketBilling {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Product> cart = new ArrayList<>();

        while (true) {

            System.out.println("\n===== SUPERMARKET BILLING SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Cart");
            System.out.println("3. Generate Bill");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    if (price <= 0 || quantity <= 0) {
                        System.out.println("Invalid Product Details!");
                        break;
                    }

                    cart.add(new Product(id, name, price, quantity));
                    System.out.println("Product Added Successfully!");
                    break;

                case 2:
                    if (cart.isEmpty()) {
                        System.out.println("Cart is Empty!");
                    } else {
                        System.out.println("\nProduct Details:");
                        for (Product p : cart) {
                            p.display();
                        }
                    }
                    break;

                case 3:
                    if (cart.isEmpty()) {
                        System.out.println("No Products in Cart!");
                        break;
                    }

                    double total = 0;

                    System.out.println("\n===== CUSTOMER BILL =====");

                    for (Product p : cart) {
                        System.out.println(p.name + " x "
                                + p.quantity + " = Rs." + p.getTotal());
                        total += p.getTotal();
                    }

                    System.out.println("-------------------------");
                    System.out.println("Total Amount: Rs." + total);
                    System.out.println("Thank You for Shopping!");

                    cart.clear();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
