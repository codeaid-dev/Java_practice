public class UNIXTime {
  public static void main(String[] args) {
    long start = System.currentTimeMillis();
    String str = "";
    while (!str.equals("abcdefghijklmnopqrstuvwxyz")) {
      str = IO.readln("入力>>");
    }
    long end = System.currentTimeMillis();
    IO.println("かかった時間："+(end-start)/1000+"秒");
  }
}
