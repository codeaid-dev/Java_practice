public class Ex4 {
  public static void main(String[] args) {
    String frt1="Apple",frt2="Banana";
    String veg1="Carrot",veg2="Onion";
    String s = IO.readln("どれですか？>>");
    if (s.equals(frt1) || s.equals(frt2)) {
      IO.println("フルーツです");
    } else if (s.equals(veg1) || s.equals(veg2)) {
      IO.println("野菜です");
    } else {
      IO.println("それはありません");
    }
  }
}
