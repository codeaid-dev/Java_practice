import java.util.Scanner;

public class CharMissingTime {
  public static void main(String[] args) {
    String alp[] = {"A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z",};
    int hide = (int)(Math.random() * 26);
    String str = "";
    for (int i=0; i<alp.length; i++) {
      if (i != hide) {
        str += alp[i];
      }
    }
    IO.println(str + "\n");
    IO.print("抜けているのは？>");

    long start = System.currentTimeMillis();

    Scanner scan = new Scanner(System.in);
    String ans = scan.nextLine();

    long end = System.currentTimeMillis();

    if (ans.equalsIgnoreCase(alp[hide])) {
      IO.println("正解！\n");
      IO.println("かかった時間：" + Long.toString((end - start) / 1000) + "秒\n");
    } else {
      IO.println("不正解\n正解は「"+alp[hide]+"」\n");
    }

    scan.close();
  }
}
