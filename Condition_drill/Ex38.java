public class Ex38 {
  public static void main(String[] args) {
    String[] s = IO.readln("入力 >>").split(",");
    String str = s[0];
    int step = Integer.parseInt(s[1]);
    String result = "";
    for (int i=0; i<str.length(); i+=step) {
      if (i >= str.length()) {
        result += str.substring(i);
      } else {
        result += str.substring(i,i+1);
      }
    }
    IO.println(result);
  }
}
