import java.util.LinkedList;

// For one motorcycle in the inventory
class Motorcycle {
    String id;
    String brand;
    String model;
    int quantity;

    // Constructor
    Motorcycle(String id, String brand, String model, int quantity) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.quantity = quantity;
    }

    // To print the motorcycle
    public String toString() {
        return id + " | " + brand + " " + model + " | Qty: " + quantity;
    }
}

public class LinkedListPractice {

    public static void main(String[] args) {

        // Linked list that will hold all the stocks
        LinkedList<Motorcycle> inventory = new LinkedList<>();

        // Adding new stocks
        System.out.println("ADD NEW STOCKS");
        inventory.add(new Motorcycle("MP-001", "Yamaha", "Mio i125", 10));
        inventory.add(new Motorcycle("MP-002", "Honda", "Click 125", 15));
        inventory.add(new Motorcycle("MP-003", "Suzuki", "Raider 150", 8));
        inventory.add(new Motorcycle("MP-004", "Honda", "Beat", 12));
        inventory.add(new Motorcycle("MP-099", "Yamaha", "Wrong Model", 3)); // this one is a mistake
        printAll(inventory);

        // Deleting the wrong stock
        System.out.println();
        System.out.println("DELETE WRONG STOCK (MP-099)");
        boolean isDeleted = deleteStock(inventory, "MP-099");
        if (isDeleted == true) {
            System.out.println("MP-099 was deleted.");
        } else {
            System.out.println("MP-099 was not found.");
        }
        printAll(inventory);

        // Sort by brand
        System.out.println();
        System.out.println("SORT BY BRAND");
        sortByBrand(inventory);
        printAll(inventory);

        // Search by brand
        System.out.println();
        System.out.println("SEARCH BY BRAND: Honda");
        searchBrand(inventory, "Honda");

        // Search by ID (existing)
        System.out.println();
        System.out.println("SEARCH BY ID: MP-003");
        searchId(inventory, "MP-003");

        // Search by ID (doesn't exist)
        System.out.println();
        System.out.println("SEARCH BY ID: MP-555");
        searchId(inventory, "MP-555");
    }

    // Prints everything in the list
    public static void printAll(LinkedList<Motorcycle> inventory) {
        for (int i = 0; i < inventory.size(); i++) {
            System.out.println(inventory.get(i));
        }
    }

    // looks for the id then removes it if found
    public static boolean deleteStock(LinkedList<Motorcycle> inventory, String id) {
        for (int i = 0; i < inventory.size(); i++) {
            if (inventory.get(i).id.equals(id)) {
                inventory.remove(i);
                return true;
            }
        }
        return false; // goes through the whole list and no match
    }

    // Bubble sort: compares two neighbors and swaps them if they're in the wrong order
    public static void sortByBrand(LinkedList<Motorcycle> inventory) {
        for (int i = 0; i < inventory.size() - 1; i++) {
            for (int j = 0; j < inventory.size() - 1 - i; j++) {
                Motorcycle first = inventory.get(j);
                Motorcycle second = inventory.get(j + 1);

                // compareTo is more than 0 if first comes after second alphabetically
                if (first.brand.compareTo(second.brand) > 0) {
                    inventory.set(j, second);
                    inventory.set(j + 1, first);
                }
            }
        }
    }

    // Shows all motorcycles with the same brand
    public static void searchBrand(LinkedList<Motorcycle> inventory, String brand) {
        boolean found = false;
        for (int i = 0; i < inventory.size(); i++) {
            if (inventory.get(i).brand.equals(brand)) {
                System.out.println(inventory.get(i));
                found = true;
            }
        }
        if (found == false) {
            System.out.println("No stock found for " + brand + "\n");
        }
    }

    // Shows the motorcycle with the same id
    public static void searchId(LinkedList<Motorcycle> inventory, String id) {
        boolean found = false;
        for (int i = 0; i < inventory.size(); i++) {
            if (inventory.get(i).id.equals(id)) {
                System.out.println(inventory.get(i));
                found = true;
            }
        }
        if (found == false) {
            System.out.println("No stock found for " + id + "\n");
        }
    }
}