public class Ex1 {
  public static void main(String[] args) {
    String source = "Hello, World!";
    IO.println(source.matches(".*"));
    IO.println(source.matches(".+"));
    IO.println(source.matches(".{0,}"));
  }
}
