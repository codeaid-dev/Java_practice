import java.util.Scanner;
public class Ex7 {
  public static void main(String[] args) {
    IO.print("入力>>");
    String str = new Scanner(System.in).nextLine();
    if (str.matches("\\S*")) {
      if (str.length() == 0) {
        IO.println("空です");
      } else {
        IO.println("そうです");
      }
    } else {
      IO.println("空白文字が含まれています");
    }
  }
}
