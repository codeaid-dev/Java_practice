public class Ex24 {
  public static void main(String[] args) {
    int dist = Integer.parseInt(IO.readln("距離 >>"));
    int speed = Integer.parseInt(IO.readln("時速 >>"));
    IO.println("AからBへは"+(dist/speed)+"時間"+(int)((double)dist%speed/speed*60)+"分必要です");
  }
}
