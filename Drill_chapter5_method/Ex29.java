void main() {
  String str = IO.readln("文字列を入力: ");
  IO.println(swapCase(str));
}

public static String swapCase(String str) {
  char[] letter = str.toCharArray();
  String result = "";
  for (char moji : letter) {
    if (Character.isUpperCase(moji)) {
      result += Character.toLowerCase(moji);
    } else if (Character.isLowerCase(moji)) {
      result += Character.toUpperCase(moji);
    } else {
      result += moji;
    }
  }
  return result;
}
