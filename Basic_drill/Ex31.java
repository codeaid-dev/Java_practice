public class Ex31 {
  public static void main(String[] args) {
    int D = Integer.parseInt(IO.readln("巣穴の距離 >>"));
    int L = Integer.parseInt(IO.readln("大ジャンプの距離 >>"));
    IO.println("必要回数："+((D/L)+(D%L)));
  }
}
