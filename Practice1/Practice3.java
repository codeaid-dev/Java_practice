public class Practice3 {
  public static void main(String[] args) {
    String s1 = IO.readln("入力1 >>");
    String s2 = IO.readln("入力2 >>");
    if (s1.toUpperCase().equals(s2.toUpperCase())) {
//    if (s1.equalsIgnoreCase(s2)) {
      IO.println("同じです");
    } else {
      IO.println("違います");
    }
  }
}
