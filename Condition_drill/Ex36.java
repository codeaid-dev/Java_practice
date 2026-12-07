public class Ex36 {
  public static void main(String[] args) {
    IO.print("入力:");
    String src = new java.util.Scanner(System.in).nextLine();
    String dst = "";
    for (int i=src.length()-1; i>=0; i--) {
        if (src.charAt(i) == '>') {
            dst += '<';
        } else {
            dst += '>';
        }
    }
    IO.println(src);
    IO.println(dst);
  }
}
