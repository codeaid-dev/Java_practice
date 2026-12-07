import java.util.Scanner;

public class Ex41 {
  public static void main(String[] args) {
    IO.print("入力 >>");
    int num = new Scanner(System.in).nextInt();
    for (int i = 0; i < num; i++) {
      IO.print((i / 5) % 10);
    }
  }
}
