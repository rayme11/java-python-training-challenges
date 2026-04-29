// --- Java Arrays Study Notes ---
// In Java, arrays are fixed-size, ordered collections of elements of the same type.
// Syntax: int[] arr = new int[5]; // creates an array of 5 integers, all initialized to 0
// You can also initialize directly: int[] arr = {1, 2, 3, 4, 5};
// Access elements by index: arr[0] gives the first element (indices start at 0)
// The length of an array is accessed with arr.length (no parentheses)
// Arrays are useful for storing sequences of data when the number of elements is known and does not change.
// In this exercise, we use arrays to store the list of numbers to search for pairs that sum to a target value.
// Arrays provide fast O(1) access by index, but their size cannot be changed after creation.
// For dynamic collections, use ArrayList instead.
// --- End Java Arrays Study Notes ---


// The "two sum" exercise is a classic programming problem. You are given an array (or list) of numbers and a target value. The task is to find two different numbers in the array that add up to the target value. You need to return the indices (or positions) of these two numbers.

// Key points:

// The array can have positive, negative, or zero values.
// There is usually only one solution, but sometimes you may be asked to find all pairs.
// You cannot use the same element twice (i.e., you can’t add a number to itself unless it appears twice in the array).
// The challenge is to find an efficient way to identify the two numbers, not just to check every possible pair.
// Here are some sample arrays (lists) and target values you can use to practice the two sum exercise:

// Array: [2, 7, 11, 15], Target: 9
// Array: [1, 5, 3, 6], Target: 8
// Array: [0, -1, 2, -3, 4], Target: 1
// Array: [10, 22, 28, 29, 30, 40], Target: 54
// Array: [3, 2, 4], Target: 6

import java.util.Arrays;


class twosum_test{
    static void findValues(int[] values, int valueToSum) {
        boolean found = false;
        for (int i = 0; i < values.length; i++) {
            for (int j = 0; j < values.length; j++) {
                if (i != j && values[i] + values[j] == valueToSum) {
                    System.out.println("Match: values[" + i + "]=" + values[i] +
                                       " + values[" + j + "]=" + values[j] +
                                       " = " + valueToSum);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No pairs found that sum to " + valueToSum);
        }
    }




    public static void main(String[] args) {
        findValues(new int[]{2, 7, 11, 15}, 9);
        findValues(new int[]{10,22,28,29,30,40}, 54);
        findValues(new int[]{1,5,5,5,3,9}, 8);
    }

}