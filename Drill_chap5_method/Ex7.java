void main() {
  IO.println("結果：" + multiply(2, 3));
  IO.println("結果：" + multiply(2, 3, 6));
}

public static int multiply(int a, int b) {
  return a * b;
}

public static int multiply(int a, int b, int c) {
  return a * b * c;
}
