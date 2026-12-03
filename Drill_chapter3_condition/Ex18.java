void main() {
  int uranai = new java.util.Random().nextInt(10);
  if (uranai == 0) {
    IO.println("今日は最高");
  } else if (uranai >= 1 && uranai <= 3) {
    IO.println("今日はそこそこ");
  } else if (uranai >=4 && uranai <= 7) {
    IO.println("今日はまぁまぁ");
  } else {
    IO.println("今日は最悪・・・");
  }
}
