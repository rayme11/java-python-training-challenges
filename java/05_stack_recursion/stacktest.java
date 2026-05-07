// Java Stack: Concepts, Usage, Pros & Cons
//
// What is a Stack?
// A stack is a linear data structure that follows the Last-In, First-Out (LIFO) principle.
//
// How to use a Stack in Java:
//   Stack<Integer> stack = new Stack<>();
//   stack.push(1);      // Add to top
//   int top = stack.pop();   // Remove from top
//   int peek = stack.peek(); // View top
//   boolean empty = stack.isEmpty();
//
// Pros:
//   - Simple to use for LIFO operations
//   - Useful for undo features, parsing, backtracking
//   - Built-in in Java (Stack, Deque)
// Cons:
//   - Not efficient for random access
//   - Stack class is synchronized (slower); prefer ArrayDeque for performance
//
// Example: Reverse a string using a stack

import java.util.Stack;

class stacktest {
    static String reverse(String text) {

        Stack<String> stack = new Stack<>();
        String reverseString = "";

        for (char c: text.toCharArray()){
            stack.push(String.valueOf(c));
            }

        while (!stack.isEmpty()){
              reverseString = reverseString + stack.peek();
              stack.pop();
        }
        return reverseString;
    }

    public static void main(String[] args) {
        System.out.println(reverse("This is my test"));
    }
}