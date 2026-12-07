public class Ex5 {
  public static void main(String[] args) {
    IO.print("入力1 >>");
    String s1 = new java.util.Scanner(System.in).nextLine();
    IO.print("入力2 >>");
    String s2 = new java.util.Scanner(System.in).nextLine();
    if (s1.equalsIgnoreCase(s2)) {
      IO.println("同じです");
    } else {
      IO.println("違います");
    }

    s1 = s1.toUpperCase();
    s2 = s2.toUpperCase();
    if (s1.equals(s2)) {
      IO.println("同じです");
    } else {
      IO.println("違います");
    }
  }
}
