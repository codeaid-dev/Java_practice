public class Ex13 {
  public static void main(String[] args) {
    String s1 = IO.readln("入力1>>");
    String s2 = IO.readln("入力2>>");
    int cnt=0;
    for (int i=0; i<s1.length(); i++) {
      if (s1.charAt(i) == s2.charAt(i)) {
        cnt++;
      }
    }
    IO.println("同じ文字は："+cnt+"個");
  }
}
