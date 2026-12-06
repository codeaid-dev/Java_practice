void main() {
  String input = IO.readln("入力>>");
  if (containsDigit(input)) {
    IO.println("数字が含まれています");
  } else {
    IO.println("数字が含まれていません");
  }
}

public static boolean containsDigit(String str) {
  for (char c : str.toCharArray()) {
    if (Character.isDigit(c)) return true;
  }
  return false;
}
