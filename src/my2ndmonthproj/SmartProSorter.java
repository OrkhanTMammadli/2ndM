package my2ndmonthproj;

import java.io.*;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class SmartProSorter {
    public static void main(String[] args) {
        Map<Integer, Product> map1 = new TreeMap<>();
        map1.put(1, new Product("Seiko 5 Sports", 660.00, "Diving "));
        map1.put(2, new Product("Tissot Seastar 1000 m", 1590.00, "Diving "));
        map1.put(3, new Product("Orient Contemporary", 750.00, "Open-heart "));
        map1.put(4, new Product("Casio ABL", 150.00, "Vintage"));
        map1.put(5, new Product("Raymond Weil Maestro", 3300.00, "Moonphase"));
        map1.put(6, new Product("Casio G-Shock", 400, "Electronic sport"));
        map1.put(7, new Product("Raymond Weil Freelancer", 5200.00, "Open-heart"));
        int choice;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("\n--- Welcome to the Watches Smart Product Sorter ---");
            System.out.print("\n");
            System.out.println("1. Add Watch");
            System.out.println("2. Delete Watch by ID");
            System.out.println("3. Update Watch by ID");
            System.out.println("4. Find Watch by ID");
            System.out.println("5. Get All Watches");
            System.out.println("6. Sorting by Watch Price");
            System.out.println("7. Sorting by Watch Name");
            System.out.println("8. Exit");
            System.out.print("\n");
            System.out.print("Your choice: ");
            try {
                choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        System.out.println("Enter a new ID for the watch: ");
                        int newId = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter the watch name and model: ");
                        String name = sc.nextLine();
                        System.out.println("Enter the watch price: ");
                        double price = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Enter the watch type: ");
                        String type = sc.nextLine();
                        map1.put(newId, new Product(name, price, type));
                        System.out.println("The watch was successfully added to the list!");
                        break;
                    case 2:
                        System.out.println("Enter the ID of the watch to delete: ");
                        int deleteId = sc.nextInt();
                        sc.nextLine();
                        if (map1.containsKey(deleteId)) {
                            map1.remove(deleteId);
                            System.out.println("Watch with ID " + deleteId + " successfully deleted.");
                        } else {
                            System.out.println("Watch with ID " + deleteId + " not found.");
                        }
                        break;
                    case 3:
                        System.out.println("Enter the ID of the watch to update: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();
                        if (map1.containsKey(updateId)) {
                            sc.nextLine();
                            System.out.println("Enter the new watch name and model: ");
                            String newName = sc.nextLine();
                            System.out.println("Enter the new watch price: ");
                            double newPrice = sc.nextDouble();
                            sc.nextLine();
                            System.out.println("Enter the new watch type: ");
                            String newType = sc.nextLine();
                            map1.put(updateId, new Product(newName, newPrice, newType));
                            System.out.println("Watch with ID " + updateId + " successfully updated.");
                        } else {
                            System.out.println("Watch with ID " + updateId + " not found.");
                        }
                        break;
                    case 4:
                        System.out.println("Enter the ID of the watch to find: ");
                        int findId = sc.nextInt();
                        sc.nextLine();
                        if (map1.containsKey(findId)) {
                            Product foundProduct = map1.get(findId);
                            System.out.println("\n--- Watch Found ---");
                            System.out.println("ID: " + findId + foundProduct.toString());
                        } else {
                            System.out.println("Watch with ID " + findId + " not found.");
                        }
                        break;
                    case 5:
                        System.out.println("\n--- All Watches ---");
                        for (Map.Entry<Integer, Product> entry : map1.entrySet()) {
                            System.out.println("ID: " + entry.getKey() + entry.getValue());
                        }
                        break;
                    case 6:
                        System.out.println("\n--- Sorting Watches by Price ---");
                        TreeMap<Product, Integer> sortedbyPrice = new TreeMap<>(new ProductPriceComparator());
                        for (Map.Entry<Integer, Product> entry : map1.entrySet()) {
                            sortedbyPrice.put(entry.getValue(), entry.getKey());
                        }
                        for (Map.Entry<Product, Integer> entry : sortedbyPrice.entrySet()) {
                            System.out.println("ID: " + entry.getValue() + entry.getKey());
                        }
                        try (BufferedWriter bw = new BufferedWriter(new FileWriter("WatchesbyPrice.txt"))) {
                            System.out.println("\nWriting sorted Price data to the file...");
                            for (Map.Entry<Product, Integer> entry : sortedbyPrice.entrySet()) {
                                bw.write("ID: " + entry.getValue() + entry.getKey());
                                bw.newLine();
                            }
                            System.out.println("Data successfully written to WatchesbyPrice.txt.");
                        } catch (IOException e) {
                            System.out.println("An error occurred while writing to the file: " + e.getMessage());
                        }
                        break;
                    case 7:
                        System.out.println("\n--- Sorting Watches by Name ---");
                        TreeMap<Product, Integer> sortedByName = new TreeMap<>(new ProductNameComparator());
                        for (Map.Entry<Integer, Product> entry : map1.entrySet()) {
                            sortedByName.put(entry.getValue(), entry.getKey());
                        }
                        for (Map.Entry<Product, Integer> entry : sortedByName.entrySet()) {
                            System.out.println("ID: " + entry.getValue() + entry.getKey());
                        }
                        try (BufferedWriter bw = new BufferedWriter(new FileWriter("WatchesbyName.txt"))) {
                            System.out.println("\nWriting sorted Names data to the file...");
                            for (Map.Entry<Product, Integer> entry : sortedByName.entrySet()) {
                                bw.write("ID: " + entry.getValue() + entry.getKey());
                                bw.newLine();
                            }
                            System.out.println("Data successfully written to WatchesbyName.txt.");
                        } catch (IOException e) {
                            System.out.println("An error occurred while writing to the file: " + e.getMessage());
                        }
                        break;
                    case 8:
                        System.out.println("Exiting the system. ");
                        break;
                    case 9:
                    default:
                        System.out.println("Please enter a number from the menu!");
                }
            } catch (InputMismatchException exception) {
                System.out.println("Please enter a NUMBER, not a letter!");
                break;
            }
        } while (choice != 8);
        sc.close();
    }
}
