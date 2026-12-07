public class Ex2 {
  public static void main(String[] args) {
    String source = "<p>Thank you!</p>";
//    IO.println(source.matches("^<.+>$"));
    IO.println(source.matches("<.+>"));
  }
}
