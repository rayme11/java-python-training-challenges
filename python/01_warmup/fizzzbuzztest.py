def solve(n: int) -> list[str]:
    result: list[str] = []

    for i in range(1, n + 1):
        if ( i % 15 == 0):
            result.append("FizzBuzz")
        elif (i % 3 == 0):
            result.append("Fizz")
        elif (i % 5 ==0):
            result.append("Buzz")
        else:
            result.append(str(i))

    return result



if __name__ == "__main__":
    print("Hello student")
    print("Checking values for 1", solve(1))
    print("Checking values for 5", solve(5))
    print("Checking values for 15", solve(15))
