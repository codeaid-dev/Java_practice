public class Ex21 {
  public static void main(String[] args) {
    IO.print("入力1 >>");
    int n1 = new java.util.Scanner(System.in).nextInt();
    IO.print("入力2 >>");
    int n2 = new java.util.Scanner(System.in).nextInt();
    IO.println(n1+"x"+n2+"="+(n1*n2)+"の結果は"+(String.valueOf(n1*n2).length())+"桁");
  }
}
