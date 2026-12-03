<<<<<<< HEAD
void main() {
  int e = Integer.parseInt(IO.readln("英語 >>"));
  int m = Integer.parseInt(IO.readln("数学 >>"));
  IO.println("英語"+e+"点、数学"+m+"点の平均点は"+(double)(e+m)/2+"点です");
=======
public class Ex10 {
  public static void main(String[] args) {
    IO.print("英語 >>");
    int e = new java.util.Scanner(System.in).nextInt();
    IO.print("数学 >>");
    int m = new java.util.Scanner(System.in).nextInt();
    IO.println("英語"+e+"点、数学"+m+"点の平均点は"+(double)(e+m)/2+"点です");
  }
>>>>>>> 50380705f4011fa5b456ada7026fe11571aa42cc
}
