import model.Product;
import service.InventoryService;

import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);
    static InventoryService shop = new InventoryService("inventory_data.csv");

    public static void main(String[] args) {
        System.out.println("inventory tracker");
        System.out.println("(saves to inventory_data.csv)");

        boolean keepGoing = true;
        while (keepGoing) {
            System.out.println();
            System.out.println("1 list");
            System.out.println("2 add");
            System.out.println("3 change qty");
            System.out.println("4 search");
            System.out.println("5 low stock");
            System.out.println("6 delete");
            System.out.println("0 quit");
            System.out.print("choice: ");

            String choice = input.nextLine().trim();

            if (choice.equals("1")) {
                printList(shop.getAll());
            } else if (choice.equals("2")) {
                addItem();
            } else if (choice.equals("3")) {
                changeQty();
            } else if (choice.equals("4")) {
                System.out.print("search: ");
                printList(shop.search(input.nextLine()));
            } else if (choice.equals("5")) {
                System.out.println("low stock:");
                printList(shop.lowStock());
            } else if (choice.equals("6")) {
                System.out.print("id to delete: ");
                if (shop.delete(input.nextLine().trim())) {
                    System.out.println("deleted");
                } else {
                    System.out.println("not found");
                }
            } else if (choice.equals("0")) {
                keepGoing = false;
                System.out.println("bye");
            } else {
                System.out.println("pick 0-6");
            }
        }
    }

    static void printList(List<Product> items) {
        if (items.isEmpty()) {
            System.out.println("nothing here");
            return;
        }
        for (int i = 0; i < items.size(); i++) {
            System.out.println(items.get(i));
        }
        System.out.println("total value: " + shop.totalValue() + " yen  (" + items.size() + " items)");
    }

    static void addItem() {
        try {
            System.out.print("id: ");
            String id = input.nextLine().trim();
            System.out.print("name: ");
            String name = input.nextLine().trim();
            System.out.print("category: ");
            String cat = input.nextLine().trim();
            System.out.print("qty: ");
            int qty = Integer.parseInt(input.nextLine().trim());
            System.out.print("price: ");
            double price = Double.parseDouble(input.nextLine().trim());
            System.out.print("warn when qty hits: ");
            int min = Integer.parseInt(input.nextLine().trim());

            if (id.equals("") || name.equals("") || qty < 0 || price < 0) {
                System.out.println("id/name can't be empty, qty/price can't be negative");
                return;
            }

            Product p = new Product(id, name, cat, qty, price, min);
            if (shop.add(p)) {
                System.out.println("added");
            } else {
                System.out.println("that id is already used");
            }
        } catch (NumberFormatException e) {
            System.out.println("qty/price has to be a number");
        }
    }

    static void changeQty() {
        try {
            System.out.print("id: ");
            String id = input.nextLine().trim();
            System.out.print("change (ex: 3 or -1): ");
            int n = Integer.parseInt(input.nextLine().trim());
            if (shop.changeQty(id, n)) {
                System.out.println("updated");
            } else {
                System.out.println("wrong id or not enough stock");
            }
        } catch (NumberFormatException e) {
            System.out.println("not a number");
        }
    }
}
