public class Ex34 {
  public static void main(String[] args) {
    IO.print("入力>>");
    String s = new java.util.Scanner(System.in).nextLine();
    long total = 0;
    for (int i=1; i<10; i++) {
      char c = (char)('0'+i);
      total += i * s.chars().filter(ch -> ch == c).count();
    }
    IO.println(total);
  }
}
