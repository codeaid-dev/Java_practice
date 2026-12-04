void main() {
  String word = IO.readln("文字列を入力: ");
  int result = numTotalString(word);
  IO.println("合計："+result);
}

public static int numTotalString(String str) {
  char[] letter = str.toCharArray();
  int total = 0;
  for (char c : letter) {
    if (Character.isDigit(c)) {
      total += Character.getNumericValue(c);
    }
  }
  return total;
}
