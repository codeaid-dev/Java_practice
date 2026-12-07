public class Ex12 {
  public static void main(String[] args) {
    IO.print("入力 >>");
    String s = new java.util.Scanner(System.in).nextLine();
    IO.print("オフセット >>");
    int n = new java.util.Scanner(System.in).nextInt();
    IO.println(s);
    IO.println(s.substring(n));
  }
}
