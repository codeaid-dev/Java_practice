import java.util.Scanner;
public class Ex6 {
  public static void main(String[] args) {
    IO.print("入力>>");
    String str = new Scanner(System.in).nextLine();
    if (str.matches("[A-Z].+[a-z]")) {
      IO.println("そうです");
    } else {
      IO.println("違います");
    }
  }
}
