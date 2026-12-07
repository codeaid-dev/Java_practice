public class Ex20 {
  public static void main(String[] args) {
    String s1 = IO.readln("入力 >>");
    String s2 = IO.readln("数える文字 >>");
    String[] s1s = s1.split("");
    int count=0;
    for (String comp : s1s) {
      if (comp.equals(s2)) {
        count++;
      }
    }
    IO.println("\""+s1+"\""+"にある"+"\""+s2+"\""+"の数は、"+count+"個");
  }
}
