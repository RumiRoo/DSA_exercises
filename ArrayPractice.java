import java.util.Scanner;

public class ArrayPractice {

    public static void main(String[] args) {
        // One Scanner for the whole program (reads what's' typed)
        Scanner input = new Scanner(System.in);

        sumOfElements();
        searchElement(input);
        sumOfUserInput(input);

        input.close();
    }

    // Coursera Practice 1: Sum of all elements in an array
    static void sumOfElements() {
        System.out.println("Coursera Practice 1: Sum of Array");

        int[] numbers = {25, 4, 16, 9, 10};
        int sum = 0;

        // Visits each box in the array and add its value to sum
        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
        }

        System.out.println("The sum of the array elements is: " + sum);
    }

    // Coursera Practice 2: Search for a number in an array
    static void searchElement(Scanner input) {
        System.out.println("\nCoursera Practice 2: Search in Array");

        int[] numbers = {7, 12, 30, 45, 58};

        System.out.print("Enter an integer to search for: ");
        int target = input.nextInt();

        boolean found = false;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                found = true;
                break; // stop looking once foumd
            }
        }

        if (found) {
            System.out.println(target + " was found in the array.");
        } else {
            System.out.println(target + " was not found in the array.");
        }
    }

    // Coursera Practice 3: Get five numbers from the user and add them
    static void sumOfUserInput(Scanner input) {
        System.out.println("\nCoursera Practice 3: Sum of User Input");

        int[] numbers = new int[5]; // 5 empty boxes
        int sum = 0;

        // Store each entered value in the array
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter integer " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // Add up all the stored values
        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
        }

        System.out.println("\nThe sum of the array elements is: " + sum);
    }
}