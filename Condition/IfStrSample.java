public class IfStrSample {
  public static void main(String[] args) {
    String str = "Hello";
    if (str.equals("hello")) {
      IO.println("equals()で比較し同じ");
    } else if (str.equalsIgnoreCase("hello")) {
      IO.println("equalsIgnoreCase()で比較し同じ");
    }
    String str1 = "Good morning";
    String str2 = "Good ";
    String str3 = "Good morning";
    if (str1 == str2 + "morning") {
      IO.println("==で比較し同じ");
    } else if (str1.equals(str2 + "morning")) {
      IO.println("equals()で比較し同じ");
    }
    if (str1 == str3) {
      IO.println("==で比較し同じ");
    }
  }
}
