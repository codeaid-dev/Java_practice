public class Ex14 {
  public static void main(String[] args) {
    String word = "   Hello World!   ";
    IO.println(word.stripTrailing()+":");
    IO.println(word.stripLeading()+":");
    IO.println(word.strip()+":");
//    IO.println(word.trim()+":");
  }
}
