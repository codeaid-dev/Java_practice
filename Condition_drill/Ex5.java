public class Ex5 {
  public static void main(String[] args) {
    String s1 = IO.readln("入力1 >>");
    String s2 = IO.readln("入力2 >>");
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
