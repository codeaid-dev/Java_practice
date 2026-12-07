import java.util.ArrayList;
import java.util.List;

public class Ex38 {
  public static void main(String[] args) {
    ArrayList<String> colors = new ArrayList<>(List.of("red","green","blue","white","black","orange"));
    IO.print("入力>>");
    String s = new java.util.Scanner(System.in).nextLine();
    colors.remove(s);
    IO.println(colors.toString());
  }
}
