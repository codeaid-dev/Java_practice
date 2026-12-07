public class StrStrip {
  public static void main(String[] args) {
    String str = "    あいうabcde  fghiえお　　   \n";
    IO.println(str);
    IO.println(str.strip());
    IO.println(str.stripLeading());
    IO.println(str.stripTrailing());
  }
}
