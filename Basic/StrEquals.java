public class StrEquals {
  public static void main(String[] args) {
    String str = "Hello";
    IO.println(str.equals("hello")); // false
    IO.println(str.equalsIgnoreCase("hello")); // true
    String str1 = "Good morning";
    String str2 = "Good ";
    IO.println(str1 == str2 + "morning"); // false
    IO.println(str1.equals(str2 + "morning")); // true
  }
}
