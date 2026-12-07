public class Bingo {
  public static void main(String[] args) {
    IO.print("【数あてゲーム】");
    int ans = new java.util.Random().nextInt(10);
    for (int i = 0; i < 5; i++) {
      int num = Integer.parseInt(IO.readln("０〜９の数字を入力してください:"));
      if (ans == num) {
        IO.println("アタリ！");
        break;
      } else {
        IO.println("違います。");
      }
    }
    IO.println("ゲームを終了します");
  }
}