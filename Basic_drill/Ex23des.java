public class Ex23des {
  public static void main(String[] args) {
    // 文字列
    String str = "sample";
    IO.println(String.format("「%s」", str));
    IO.printf("「%s」\n",str);
    IO.println(String.format("「%10s」", str));
    IO.printf("「%10s」\n",str);
    IO.println(String.format("「%-10s」", str));
    IO.printf("「%-10s」\n",str);
    IO.println(String.format("「%.2s」", str));
    IO.printf("「%.2s」\n",str);
    IO.println(String.format("「%.7s」", str));
    IO.printf("「%.7s」\n",str);
    IO.println(String.format("「%2$s」「%1$s」", str, "これが先"));
    IO.printf("「%2$s」「%1$s」\n",str, "これが先");
    // 整数と浮動小数点
    int numd = 128;
    IO.println(String.format("「%d」", numd));
    IO.printf("「%d」\n",numd);
    IO.println(String.format("「%05d」", numd));
    IO.printf("「%05d」\n",numd);
    IO.println(String.format("「%x」", numd));
    IO.printf("「%x」\n",numd);
    double numf = 1.23456;
    IO.println(String.format("「%f」", numf));
    IO.printf("「%f」\n",numf);
    IO.println(String.format("「%.3f」", numf));
    IO.printf("「%.3f」\n",numf);
    // 日付
    java.util.Date d = new java.util.Date();
    IO.println(String.format("%tY年%tm月%td日", d,d,d));
    IO.printf("%tY年%tm月%td日\n",d,d,d);
    IO.println(String.format("%tH時%tM分%tS秒", d,d,d));
    IO.printf("%tH時%tM分%tS秒\n",d,d,d);
    IO.println(String.format("%tT", d));
    IO.printf("%tT\n",d);
    IO.println(String.format("%tD", d));
    IO.printf("%tD\n",d);
    IO.println(String.format("%tF", d));
    IO.printf("%tF\n",d);
  }
}
