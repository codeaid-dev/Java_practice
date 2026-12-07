public class Ex7 {
  public static void main(String[] args) {
    IO.print("上底 >>");
    int up = new java.util.Scanner(System.in).nextInt();
    IO.print("下底 >>");
    int bottom = new java.util.Scanner(System.in).nextInt();
    IO.print("高さ >>");
    int height = new java.util.Scanner(System.in).nextInt();
    IO.println("上底"+up+"cmと下底"+bottom+"cmで高さ"+height+"cmの台形の面積は"+(up+bottom)*height/2+"平方cmです");
  }
}
