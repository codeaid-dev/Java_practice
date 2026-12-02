public class Ex7 {
  public static void main(String[] args) {
    int up = Integer.parseInt(IO.readln("上底 >>"));
    int bottom = Integer.parseInt(IO.readln("下底 >>"));
    int height = Integer.parseInt(IO.readln("高さ >>"));
    IO.println("上底"+up+"cmと下底"+bottom+"cmで高さ"+height+"cmの台形の面積は"+(up+bottom)*height/2+"平方cmです");
  }
}
