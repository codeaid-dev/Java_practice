public class Practice3 {
  public static void main(String[] args) {
    IO.print("入力1 >>");
    String s1 = new java.util.Scanner(System.in).nextLine();
//    s1 = s1.toUpperCase();
    IO.print("入力2 >>");
    String s2 = new java.util.Scanner(System.in).nextLine();
//    s2 = s2.toUpperCase();
    if (s1.toUpperCase().equals(s2.toUpperCase())) {
//    if (s1.equalsIgnoreCase(s2)) {
      IO.println("同じです");
    } else {
      IO.println("違います");
    }
  }
}
