void main() {
  IO.println("結果：" + reverseString("hello"));
  IO.println("結果：" + reverseString("おはよう"));
}

public static String reverseString(String str) {
  String result = "";
  for (int i = str.length()-1; i >= 0; i--) {
    result += str.charAt(i);
  }
  return result;
/*
  String[] strs = str.split("");
  for (int i = strs.length-1; i >= 0; i--) {
    result += strs[i];
  }
  return result;
*/
}
