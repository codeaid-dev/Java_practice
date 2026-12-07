public class Ex9 {
  public static void main(String[] args) {
    String str = IO.readln("メールアドレス>>");
    if (str.matches("^[\\w\\-.]+@[A-Za-z0-9.\\-]+\\.[a-zA-Z]{2,}$")) {
        IO.println("有効です");
    } else {
      IO.println("無効です");
    }
  }
}
