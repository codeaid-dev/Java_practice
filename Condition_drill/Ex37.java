public class Ex37 {
  public static void main(String[] args) {
    String s = IO.readln("入力 >>");
    int total=0;
    for (int i=1; i<=3; i++) {
      String work = "";
      for (int j=0; j<i; j++) {
        work += s;
      }
      IO.print(work + " ");
      total += Integer.parseInt(work);
    }
    IO.println("");
    IO.println(total);
  }
}
