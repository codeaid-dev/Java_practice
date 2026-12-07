public class StrCodePoint {
  public static void main(String[] args) {
    String str = "あいうえ😀";
    IO.println(str.length()); // 6
    IO.println(str.codePointCount(0, str.length())); // 5
  }
}
