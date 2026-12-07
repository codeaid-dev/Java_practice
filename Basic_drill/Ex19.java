public class Ex19 {
  public static void main(String[] args) {
    String s = IO.readln("入力 >>");
    int num = Integer.parseInt(IO.readln("文字数 >>"));
    String upper = s.substring(0,num).toUpperCase();
    IO.println(upper+s.substring(num));
  }
}
