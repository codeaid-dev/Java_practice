void main() {
  int cnt = 0;
  for (int i = 128; i <= 256; i++) {
    if (i % 8 == 0) {
      IO.print(i + " ");
      cnt++;
    }
  }
  IO.println("");
  IO.println("8の倍数は" + cnt + "個");
}
