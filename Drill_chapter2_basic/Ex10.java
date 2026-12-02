public class Ex10 {
  public static void main(String[] args) {
    IO.print("英語 >>");
    int e = new java.util.Scanner(System.in).nextInt();
    IO.print("数学 >>");
    int m = new java.util.Scanner(System.in).nextInt();
    IO.println("英語"+e+"点、数学"+m+"点の平均点は"+(double)(e+m)/2+"点です");
  }
}
