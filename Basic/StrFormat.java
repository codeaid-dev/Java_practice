import java.util.Date;
public class StrFormat {
  public static void main(String[] args) {
    String str = "samle";
    double d = 3.14159265359;
    Date c = new Date();
    IO.println(String.format("「%3s」", str));
    IO.println(String.format("「%10s」", str));
    IO.println(String.format("「%-10s」", str));
    IO.println(String.format("「%.2s」", str));
    IO.println(String.format("「%f」", d));
    IO.println(String.format("「%.2f」", d));
    IO.println(String.format("%tY年 %tm月 %td日", c,c,c));
    IO.println(String.format("%1$tH時 %1$tM分 %1$tS秒", c));
    System.out.printf("%1$tH時 %1$tM分 %1$tS秒\n", c);
  }
}
