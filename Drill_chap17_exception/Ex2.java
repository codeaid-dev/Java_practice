void main() {
  int[] numbers = {1, 2, 3};
  try {
      int num = numbers[5];
  } catch (ArrayIndexOutOfBoundsException e) {
      IO.println("配列の範囲外です");
  }
}
