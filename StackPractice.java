import java.util.Stack;

public class StackPractice {

    public static void main(String[] args) {
        balancedParentheses();
        lifoDemo();
    }

    // Practice 1: Testing the 4 strings of parentheses
    static void balancedParentheses() {
        System.out.println("Balanced Parentheses");

        System.out.println("parentheses1: " + isBalanced("((()))"));
        System.out.println("parentheses2: " + isBalanced("(()())"));
        System.out.println("parentheses3: " + isBalanced("(()"));
        System.out.println("parentheses4: " + isBalanced("())"));
    }

    // Returns true if every "(" has a matching ")" in the correct order
    static boolean isBalanced(String text) {
        Stack<Character> stack = new Stack<>();

        // Checks the string one character at a time
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);

            if (current == '(') {
                stack.push(current);
            } else if (current == ')') {
                if (stack.isEmpty()) {
                    return false;
                }
                stack.pop();
            }
        }

        // Empty stack means every "(" found its partner
        return stack.isEmpty();
    }

    // Practice 2: Last In, First Out
    static void lifoDemo() {
        System.out.println("\nPractice 2: LIFO Demo");

        Stack<String> names = new Stack<>();
        names.push("Alice");
        names.push("Bob");
        names.push("Charlie");

        // peek() looks at the top w/o removing it
        System.out.println("Top element: " + names.peek());
        System.out.println();

        // pop() removes the top so the last one in comes out first
        System.out.println("Popped element: " + names.pop());
        System.out.println("Popped element: " + names.pop());
        System.out.println("Popped element: " + names.pop());
        System.out.println();

        System.out.println("Is the stack empty? " + names.isEmpty());

        // Alice was pushed first but removed last to demo LIFO principle
    }
}
