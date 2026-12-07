public class Ex12 {
  public static void main(String[] args) {
    String s = IO.readln("入力 >>");
    int n = Integer.parseInt(IO.readln("オフセット >>"));
    IO.println(s);
    IO.println(s.substring(n));
  }
}
