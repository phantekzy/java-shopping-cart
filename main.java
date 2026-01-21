import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    char currency = '$';

    System.out.print("What item would you buy? : ");
    String item = scan.nextLine();

    System.out.print("What is the price of this item? : ");
    double price = scan.nextDouble();

    System.out.print("How many would you like to buy? : ");
    int quantity = scan.nextInt();

    double total = price * quantity;

    if (quantity > 1) {
      item += "s";
    }

    System.out.println("\n--- RECEIPT ---");
    System.out.println("Item:     " + item);
    System.out.println("Price:    " + currency + price);
    System.out.println("Quantity: " + quantity);
    System.out.println("Total:    " + currency + total);

    scan.close();
  }
}
