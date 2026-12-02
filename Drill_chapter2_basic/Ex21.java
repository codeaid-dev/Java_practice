public class Ex21 {
  public static void main(String[] args) {
    IO.print("入力 >>");
    int num = new java.util.Scanner(System.in).nextInt();
    IO.println(num+"番目の偶数は"+(num*2-2));
  }
}
