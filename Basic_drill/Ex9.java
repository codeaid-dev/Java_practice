public class Ex9 {
  public static void main(String[] args) {
    int left = Integer.parseInt(IO.readln("左辺入力 >>"));
    int right = Integer.parseInt(IO.readln("右辺入力 >>"));
    IO.println(left+"割る"+right+"は、"+left/right+"余り"+left%right+"です");
  }
}
