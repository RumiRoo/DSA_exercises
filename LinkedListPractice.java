import java.util.LinkedList;

public class LinkedListPractice {

    public static void main(String[] args) {
        // Creates the linked list and adds 3 fruits in order
        LinkedList<String> fruits = new LinkedList<>();
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("cherry");

        // Displays the original list
        System.out.println("Original List: " + fruits);

        // Inserts orange at the start
        fruits.addFirst("orange");
        System.out.println("After adding orange: " + fruits);

        // Removes banana
        fruits.remove("banana");
        System.out.println("After removing banana: " + fruits);

        // Gets the element at index 1 (2nd item)
        String item = fruits.get(1);
        System.out.println("Element at index 1: " + item);

        // Counts the remaining elements
        System.out.println("Size of the list: " + fruits.size());
    }
}