public class Practice2 {
  public static void main(String[] args) {
    String s = IO.readln("入力 >>");
    if (s.equals("雨")) {
      IO.println("傘をさす");
    } else if (s.equals("晴れ")) {
      IO.println("帽子を被る");
    } else {
      IO.println("何もしない");
    }
  }
}
