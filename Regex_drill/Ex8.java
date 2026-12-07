public class Ex8 {
  public static void main(String[] args) {
    String str = IO.readln("入力>>");
    if (str.matches("\\w{8}")) {
      IO.println("そうです");
    } else {
      IO.println("違います");
    }
  }
}
