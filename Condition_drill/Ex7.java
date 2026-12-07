public class Ex7 {
  public static void main(String[] args) {
    String words = "";
    while (words.length() < 10) {
      words += IO.readln("半角英数字入力>>");
    }
    IO.println(words.substring(0, 10));
  }
}
