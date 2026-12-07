public class Ex27 {
  public static void main(String[] args) {
    int num = Integer.parseInt(IO.readln("入力 >>"));
    int H = num/3600;
    int M = num%3600/60;
    int S = num%60;
    IO.println(H+"時間"+M+"分"+S+"秒");
  }
}
