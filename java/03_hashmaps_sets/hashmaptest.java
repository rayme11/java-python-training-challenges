// --- Java HashMap and HashSet Documentation ---
// HashMap:
// - A HashMap is a collection that stores key-value pairs.
// - Each key is unique and maps to a value.
// - Provides fast lookup, insertion, and deletion (average O(1) time).
// - Syntax example:
//     HashMap<String, Integer> map = new HashMap<>();
//     map.put("apple", 3);
//     int value = map.get("apple");
// - Useful for counting, grouping, or fast data retrieval by key.
//
// HashSet:
// - A HashSet is a collection that stores unique elements (no duplicates).
// - It does not store key-value pairs, only values.
// - Provides fast add, remove, and contains operations (average O(1) time).
// - Syntax example:
//     HashSet<String> set = new HashSet<>();
//     set.add("apple");
//     boolean exists = set.contains("apple");
// - Useful for checking membership, removing duplicates, or set operations.
// --- End Documentation ---

// Challenge:
// Given an array of integers, return true if any value appears at least twice in the array.
// Otherwise, return false.
// (Do not solve here, just use this as your exercise prompt.)

import java.util.Arrays;
import java.util.HashMap;
import java.util.*;

class hashmaptest{
   static boolean findRepeatedValues(int[] values){
       HashMap<Integer, Boolean> map = new HashMap<>();
       for (int num : values) {
           if (map.containsKey(num)) {
               System.out.println("First duplicate found: " + num);
               return true; // Duplicate found
           }
           map.put(num, true);
       }
       return false; // No duplicates found
   }


public static void main(String[] args){
     System.out.print(findRepeatedValues(new int[]{ 3, 6, 3, 8, 9,8})+ "\n");
}

}