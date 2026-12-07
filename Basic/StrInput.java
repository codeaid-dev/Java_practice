public class StrInput {
  public static void main(String[] args) {
    String[] data = IO.readln("配列に格納するデータを入力>>").split(",");
    IO.println(java.util.Arrays.toString(data));
  }
}
