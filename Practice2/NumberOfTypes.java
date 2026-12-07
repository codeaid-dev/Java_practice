public class NumberOfTypes {
  public static void main(String[] args) {
    String str = IO.readln("入力：");
    str = str.trim();

    int count = 0;
    while (str.length() > 0) {
      String w = str.substring(0, 1);
      count++;
      str = str.replace(w, "");
    }
    IO.println("種類数：" + count);
  }
}
