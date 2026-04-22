
def palindrome(word: str) -> bool:
    left = ""
    right = ""
    assertion = True  # Assume palindrome unless a mismatch is found

    for i in range(len(word)):
        left = word[i]
        rightPointer = len(word) - 1 - i
        rightChar = word[rightPointer]
        print(f'Comparing left character: {left}, to right character: {rightChar}')
        if left.lower() != rightChar.lower():
            assertion = False
            break

    return assertion


if __name__ == "__main__":
    print("We are passing the word: Casa", "to determine if it  is a palindrome, true or false =>", palindrome("Casa"))
    print("We are passing the word: noon", "to determine if it  is a palindrome, true or false =>", palindrome("noon"))
    print("We are passing the word: noon", "to determine if it  is a palindrome, true or false =>", palindrome("Noon"))
