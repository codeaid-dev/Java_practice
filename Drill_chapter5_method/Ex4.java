void main() {
  IO.println(checkEvenOdd(4));
}

public static String checkEvenOdd(int num) {
//    return (num % 2 == 0) ? "Even" : "Odd";
  if (num % 2 == 0) {
    return "Even";
  } else {
    return "Odd";
  }
}
