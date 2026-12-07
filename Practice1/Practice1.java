import java.util.Scanner;

public class Practice1 {
  public static void main(String[] args) {
    IO.println("数字を入力してください");
    Scanner s = new Scanner(System.in);
    int num = s.nextInt();
    if (num % 2 == 0) {
      IO.println("偶数です");
    } else {
      IO.println("奇数です");
    }
  }
}