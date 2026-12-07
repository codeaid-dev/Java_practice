public class Password {
  public static void main(String[] args) {
    String str = IO.readln("パスワード>>");
    IO.println(str.matches("(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[!-/_])[\\w!-/]{8,32}"));
  }
}
