public class Ex6 {
  public static void main(String[] args) {
    IO.print("半径入力 >>");
    int num = new java.util.Scanner(System.in).nextInt();
    IO.println("半径"+num+"cmの円の面積は"+num*num*3.14+"平方cmです");
  }
}
