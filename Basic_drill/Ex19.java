public class Ex19 {
  public static void main(String[] args) {
    IO.print("入力 >>");
    String s = new java.util.Scanner(System.in).nextLine();
    IO.print("文字数 >>");
    int num = new java.util.Scanner(System.in).nextInt();
    String upper = s.substring(0,num).toUpperCase();
    IO.println(upper+s.substring(num));
  }
}
