void main() {
  String s = IO.readln("入力>>");
  String[] words = s.split(",");
  String shortest = "";
  String longest = "";
  for (String word : words) {
    if (longest.length() <= word.length()) {
      longest = word;
    }
    if (shortest.length() >= word.length() || shortest.length() == 0) {
      shortest = word;
    }
  }
  IO.println("最短："+shortest+"、最長："+longest);
}
