"""
How to Use a Stack in Python
---------------------------
- Use a list as a stack:
    stack = []
    stack.append(1)    # Push
    stack.append(2)
    top = stack.pop()  # Pop (removes and returns last item)
    print(stack[-1])   # Peek (view top item)
    print(len(stack) == 0)  # IsEmpty

- For better performance, use collections.deque:
    from collections import deque
    stack = deque()
    stack.append(1)
    stack.pop()

Easy Challenge
--------------
Write a function that checks if a word is a palindrome using a stack.
A palindrome reads the same forwards and backwards (e.g., "level", "radar").

Examples:
    Input: "level"   Output: True
    Input: "hello"   Output: False

Try to solve it using stack operations!
"""

def palindromeStack(text: str) -> bool:

    stack = []
    isPalindrome = False;

    for c in text:
       stack.append(c)

    for char in text:
        if (stack[-1] == char): # continue if the top from stack match the char comparing most lef to most right chars
            print("Comparing: ", stack[-1]," ", char)
            isPalindrome = True
            stack.pop()
        else:
            print("Comparing: ", stack[-1]," ", char, " no match, thus exiting loop and returning FALSE")
            break
      
    # print(stack[-1])

    return isPalindrome


if __name__ == "__main__":
    print("Is palindrome: ", palindromeStack("car"))
    print("Is palindrome: ", palindromeStack("level"))
    print("Is palindrome: ", palindromeStack("radar"))