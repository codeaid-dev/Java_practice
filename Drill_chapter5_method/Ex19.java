void main() {
  IO.println("結果：" + countChar("hello world", 'l'));
  IO.println("結果：" + countChar("たけやぶやけた", 'け'));
}

public static int countChar(String str, char c) {
  int count = 0;
  for (int i = 0; i < str.length(); i++) {
    if (str.charAt(i) == c) {
      count++;
    }
  }
  return count;
}
