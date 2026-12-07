import java.util.Scanner;

public class Ex10 {
  public static void main(String[] args) {
    IO.print("入力>>");
    String str = new Scanner(System.in).nextLine();
    if (str.matches("(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[!-/:-@\\[-`{-~])[!-~]{8,32}")) {
      IO.println("有効です");
    } else {
      IO.println("無効です");
    }
  }
}
