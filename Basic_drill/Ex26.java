public class Ex26 {
  public static void main(String[] args) {
    IO.print("予算 >>");
    int N = new java.util.Scanner(System.in).nextInt();
    IO.print("人数 >>");
    int M = new java.util.Scanner(System.in).nextInt();
    IO.println("お年玉は"+(N / (M*1000)) * 1000+"円");
  }
}
