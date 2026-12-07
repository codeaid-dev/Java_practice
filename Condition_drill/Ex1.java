import java.util.Scanner;

public class Ex1 {
  public static void main(String[] args) {
    String input;
    int count = 1;
    do {
      IO.print(count + "回目：文字を入力(quitで終了)>");
      input = new Scanner(System.in).nextLine();
      IO.println(input);
      count++;
    } while (!input.equalsIgnoreCase("quit"));

    IO.println("終了しました。");
  }
}
