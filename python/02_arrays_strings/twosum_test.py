# """
# --- Python array module usage ---
# Python also provides a built-in array module for more memory-efficient storage of basic data types (like int, float).
# Unlike lists, arrays from the array module can only store elements of a single type (specified by a type code).
# Syntax:
#     import array
#     arr = array.array('i', [1, 2, 3, 4, 5])  # 'i' is the type code for signed int

# Common type codes:
#     'i' - signed int
#     'f' - float
#     'd' - double

# Access elements by index, just like lists:
#     print(arr[0])  # Output: 1

# Append, insert, remove elements:
#     arr.append(6)
#     arr.insert(1, 10)
#     arr.remove(3)

# Iterate over array:
#     for value in arr:
#         print(value)

# Arrays are useful when you need a large, homogeneous collection of numbers and want to save memory compared to lists.
# For most general-purpose programming, lists are preferred for their flexibility.
# --- End Python array module usage ---

# --- Python Lists (Arrays) Study Notes ---
# In Python, the built-in list type is used as a dynamic array.
# Syntax: arr = [1, 2, 3, 4, 5]  # creates a list with 5 elements
# Lists can store elements of any type, but are usually used with a single type for consistency.
# Access elements by index: arr[0] gives the first element (indices start at 0)
# The length of a list is accessed with len(arr)
# Lists are dynamic: you can append, insert, or remove elements at any time.
# Example: arr.append(6) adds 6 to the end of the list
# Lists are useful for storing sequences of data when the number of elements can change.
# In this exercise, we use lists to store the numbers to search for pairs that sum to a target value.
# Lists provide fast O(1) access by index, but inserting/removing in the middle is O(n).
# For fixed-size, more memory-efficient arrays, use the array module or numpy arrays.
# --- End Python Lists Study Notes ---

# sample1 = [2, 7, 11, 15]; target1 = 9
# sample2 = [1, 5, 3, 6]; target2 = 8
# sample3 = [0, -1, 2, -3, 4]; target3 = 1
# sample4 = [10, 22, 28, 29, 30, 40]; target4 = 54
# sample5 = [3, 2, 4]; target5 = 6


import array

def findValues(values: array.array, target: int) -> array.array:
    
    for i in range(0, len(values)):
        for j in range(0, len(values)):
            if i != j and values[i] + values[j] == target:
                print(f"Match found: values[{i}]={values[i]} + values[{j}]={values[j]} = {target}")

    return values

if __name__ == "__main__":
    arr = array.array('i', [2, 7, 11, 15])
    result = findValues(arr, 9)
    print("Returned array:", result)
    print("Another test: ", findValues(array.array('i', [10,22,33,30,10]), 40))
