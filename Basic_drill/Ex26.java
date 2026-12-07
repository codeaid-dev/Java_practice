public class Ex26 {
  public static void main(String[] args) {
    int N = Integer.parseInt(IO.readln("予算 >>"));
    int M = Integer.parseInt(IO.readln("人数 >>"));
    IO.println("お年玉は"+(N / (M*1000)) * 1000+"円");
  }
}
