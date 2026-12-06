void main() {
  int num = Integer.parseInt(IO.readln("入力 >>"));
  for (int i = 0; i < num; i++) {
    IO.print((i / 5) % 10);
  }
  IO.println();
}
