void main() {
  try {
    int result = 10 / 0;
  } catch (ArithmeticException e) {
    IO.println("0で割ることはできません");
  }
}
