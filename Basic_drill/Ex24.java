public class Ex24 {
  public static void main(String[] args) {
    IO.print("距離 >>");
    int dist = new java.util.Scanner(System.in).nextInt();
    IO.print("時速 >>");
    int speed = new java.util.Scanner(System.in).nextInt();
    IO.println("AからBへは"+(dist/speed)+"時間"+(int)((double)dist%speed/speed*60)+"分必要です");
  }
}
