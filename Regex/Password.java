public class Password {
  public static void main(String[] args) {
    IO.print("パスワード>>");
    String str = new java.util.Scanner(System.in).nextLine();
    IO.println(str.matches("(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[!-/_])[\\w!-/]{8,32}"));
  }
}
