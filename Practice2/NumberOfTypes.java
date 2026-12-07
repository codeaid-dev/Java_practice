import java.util.Scanner;

public class NumberOfTypes {
  public static void main(String[] args) {
    IO.print("入力：");
    Scanner scan = new Scanner(System.in);
    String str = scan.nextLine();
    str = str.trim();

    int count = 0;
    while (str.length() > 0) {
      String w = str.substring(0, 1);
      count++;
      str = str.replace(w, "");
    }
    IO.println("種類数：" + count);
    scan.close();
  }
}
