void main() {
  String words = "しばらくすると信号機が赤に変わった";
  int index = words.indexOf("赤");
  IO.println(words.substring(0, index)+"青"+words.substring(index+1));
}
