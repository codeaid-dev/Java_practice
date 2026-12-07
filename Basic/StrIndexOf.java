public class StrIndexOf {
  public static void main(String[] args) {
    String str = "たてかけかけたてをかけた";
    IO.println(str.indexOf("かけ")); // 2
    IO.println(str.indexOf("かけ", 4)); // 4
    IO.println(str.lastIndexOf("かけ")); // 9
    IO.println(str.lastIndexOf("かけ", 6)); // 4
  }
}
