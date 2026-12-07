public class Ex23 {
  public static void main(String[] args) {
    double a = 36.24;
    double b = 36.354;
    String str = "foobar";
    int num = 15;
    IO.println(String.format("体温は%.1fです", a));
    IO.printf("体温は%.2fです\n",b);
    IO.println(String.format("体温は%dです", (int)a));
    IO.println(String.format("「%.3s」", str));
    IO.println(String.format("「%05d」", num));
  }
}
