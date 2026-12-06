void main() {
  String[] seasons = {"春", "夏", "秋", "冬"};
  String[] months = {"3,4,5月", "6,7,8月", "9,10,11月", "1,2,12月"};
  String text = IO.readln("季節を入力>>");
  for (int i=0; i<seasons.length; i++) {
    if (seasons[i].equals(text)) {
      IO.println(months[i]);
      break;
    }
  }
}
