public class Ex4 {
  public static void main(String[] args) {
    // IO.print("ルーレットの数 >>");
    // int num = new java.util.Scanner(System.in).nextInt();
//    int num = new java.util.Scanner(System.in, "Shift-JIS").nextInt(); //for Windows
    // for JDK25
    int num = Integer.parseInt(IO.readln("ルーレットの数 >>"));
    IO.println("ゴールできる確率は" + (int)((double)1/num*100) + "%です");
  }
}
