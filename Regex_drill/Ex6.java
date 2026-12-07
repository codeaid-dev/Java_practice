public class Ex6 {
  public static void main(String[] args) {
    String str = IO.readln("入力>>");
    if (str.matches("[A-Z].+[a-z]")) {
      IO.println("そうです");
    } else {
      IO.println("違います");
    }
  }
}
