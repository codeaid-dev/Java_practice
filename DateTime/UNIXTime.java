import java.util.Scanner;
public class UNIXTime {
  public static void main(String[] args) {
    long start = System.currentTimeMillis();
    String str = "";
    while (!str.equals("abcdefghijklmnopqrstuvwxyz")) {
      IO.print("入力>>");
      str = new Scanner(System.in).nextLine();
    }
    long end = System.currentTimeMillis();
    IO.println("かかった時間："+(end-start)/1000+"秒");
  }
}
