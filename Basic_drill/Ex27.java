public class Ex27 {
  public static void main(String[] args) {
    IO.print("入力 >>");
    int num = new java.util.Scanner(System.in).nextInt();
    int H = num/3600;
    int M = num%3600/60;
    int S = num%60;
    IO.println(H+"時間"+M+"分"+S+"秒");
  }
}
