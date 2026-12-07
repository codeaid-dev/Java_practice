public class Practice5 {
  public static void main(String[] args) {
    String s1 = IO.readln("文字列入力 >>");
    String s2 = IO.readln("数える文字列 >>");
    int count = 0;
    int res = s1.indexOf(s2);
    while (res != -1) {
      count += 1;
      s1 = s1.substring(res+s2.length());
      res = s1.indexOf(s2);
    }
    IO.println(s2+"の文字数は"+count+"です");
  }
}
