
# --- Python dict and set Documentation ---
# dict:
# - A dict is a built-in Python type that stores key-value pairs.
# - Each key is unique and maps to a value.
# - Provides fast lookup, insertion, and deletion (average O(1) time).
# - Syntax example:
#     my_dict = {"apple": 3}
#     my_dict["banana"] = 5
#     value = my_dict["apple"]
# - Useful for counting, grouping, or fast data retrieval by key.
#
# set:
# - A set is a built-in Python type that stores unique elements (no duplicates).
# - It does not store key-value pairs, only values.
# - Provides fast add, remove, and membership test operations (average O(1) time).
# - Syntax example:
#     my_set = {"apple", "banana"}
#     my_set.add("cherry")
#     exists = "apple" in my_set
# - Useful for checking membership, removing duplicates, or set operations.
# --- End Documentation ---

# Challenge:
# Given a list of integers, return True if any value appears at least twice in the list.
# Otherwise, return False.
#
# Solution example (prints the first duplicate found):

def contains_duplicate(nums):
	seen = set()
	for num in nums:
		if num in seen:
			print("The number is already found: ", num)
			return True
		seen.add(num)
	return False

if __name__ == "__main__":
	arr = [1, 3, 5, 6, 9, 5, 9]
	print("Contains duplicate:", contains_duplicate(arr))