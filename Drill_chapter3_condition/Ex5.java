void main() {
  String frt1 = "Apple", frt2 = "Banana";
  String veg1 = "Carrot", veg2 = "Onion";
  String str = IO.readln("どれですか？ >>");
  if (str.equals(frt1) || str.equals(frt2)) {
    IO.println("フルーツです");
  } else if (str.equals(veg1) || str.equals(veg2)) {
    IO.println("野菜です");
  } else {
    IO.println("それはありません");
  }
}
