public class StrReplace {
  public static void main(String[] args) {
    String str1 = "Good Morning Everyone.";
    String str2 = "Tick-Tack Tick-Tack Tick-Tack";
    IO.println(str1.replace("Morning", "Bye"));
    IO.println(str2.replace('a', 'o'));
  }
}
