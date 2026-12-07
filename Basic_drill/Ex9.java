public class Ex9 {
  public static void main(String[] args) {
    IO.print("左辺入力 >>");
    int left = new java.util.Scanner(System.in).nextInt();
    IO.print("右辺入力 >>");
    int right = new java.util.Scanner(System.in).nextInt();
    IO.println(left+"割る"+right+"は、"+left/right+"余り"+left%right+"です");
  }
}
