public class Ex8 {
  public static void main(String[] args) {
    String s = IO.readln("入力>>");
    String left = "";
    String right = "";
    for (int i=0; i<s.length(); i++) {
      char c = s.charAt(i);
      
      if (c == 'A') {
        left += c;
      } else if (c == 'B') {
        right += c;
      }
      /*
      String ch = String.valueOf(c);
      if (ch.equals("A")) {
        left += ch;
      } else if (ch.equals("B")) {
        right += ch;
      }
      */
    }
    IO.println(left+right);
  }
}
