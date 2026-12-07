public class Ex22 {
  public static void main(String[] args) {
    String[] t = IO.readln("入力 >>").split(",");
    int hour = Integer.parseInt(t[0]);
    int minutes = Integer.parseInt(t[1]);
    minutes += 5;
    hour += minutes/60;
    IO.println(String.format("%02d時%02d分",hour,minutes%60));
  }
}
