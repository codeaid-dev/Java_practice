import java.util.Random;

public class Ex67 {
  public static void main(String[] args) {
    int wc = 0;
    while (true) {
      wc = Integer.parseInt(IO.readln("パスワード桁数："));
      if (wc < 4 || wc > 16) {
        IO.println("4~16までの桁数を入力してください");
        continue;
      } else break;
    }
    String[] ascii = {"a", "b", "c", "d", "E", "F", "G", "H", "0", "1", "2", "3", "4", "!", "@", "#", "$", "%"};
    String result = "";
    for (int i = 0; i < wc; i++) {
      int index = new Random().nextInt(ascii.length);
      result += ascii[index];
    }
    IO.println("password: " + result);
  }
}
