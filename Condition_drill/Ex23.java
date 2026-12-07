public class Ex23 {
  public static void main(String[] args) {
    int num = Integer.parseInt(IO.readln("要素数>>"));
    String[] result = new String[num];
    for (int i=0; i<num; i++) {
      String s = IO.readln("要素>>");
      result[i] = s;
    }
    IO.println(java.util.Arrays.toString(result));
  }
}
