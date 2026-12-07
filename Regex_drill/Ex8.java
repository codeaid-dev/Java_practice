import java.util.Scanner;

public class Ex8 {
  public static void main(String[] args) {
    IO.print("入力>>");
    String str = new Scanner(System.in).nextLine();
    if (str.matches("\\w{8}")) {
      IO.println("そうです");
    } else {
      IO.println("違います");
    }
  }
}
