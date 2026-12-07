public class CharMissing {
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
    String ans = IO.readln("抜けているのは？>");

    if (ans.equalsIgnoreCase(alp[hide])) {
      IO.println("正解！\n");
    } else {
      IO.println("不正解\n正解は「"+alp[hide]+"」\n");
    }
  }
}
