import java.util.Scanner;

public class Ex12 {
  public static void main(String[] args) {
    IO.print(">> ");
    String str = new Scanner(System.in).nextLine();
    for (int y = 0; y < 10; y++) {
      for (int x = 0; x < 10; x++) {
        if ((y % 2 == 0 && x % 2 == 1) || (y % 2 == 1 && x % 2 == 0)) {
          IO.print(str);
        } else {
          IO.print(" ");
        }
      }
      IO.println("");
    }
    IO.println("");
  }
}
