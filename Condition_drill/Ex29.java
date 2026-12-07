public class Ex29 {
  public static void main(String[] args) {
    String s = IO.readln("入力>>");
    String[] words = s.split(",");
    String shortest = words[0];
    String longest = words[0];
    for (String word : words) {
      if (longest.length() <= word.length()) {
        longest = word;
      }
      if (shortest.length() >= word.length()) {
        shortest = word;
      }
    }
    IO.println("最短："+shortest+"、最長："+longest);
  }
}
