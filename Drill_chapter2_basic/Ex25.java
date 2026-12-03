public class Ex25 {
  public static void main(String[] args) {
    IO.print("巣穴の距離 >>");
    int D = new java.util.Scanner(System.in).nextInt();
    IO.print("大ジャンプの距離 >>");
    int L = new java.util.Scanner(System.in).nextInt();
    IO.println("必要回数："+((D/L)+(D%L)));
  }
}
