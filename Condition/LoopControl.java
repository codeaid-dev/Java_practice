public class LoopControl {
  public static void main(String[] args) {
    for (int i = 0; i < 10; i++) {
      if (i == 5) {
        break; // iが5になったらループを終了
      }
      IO.print(i +" ");
    }
    IO.println("");
    for (int i = 0; i < 10; i++) {
      if (i % 2 == 0) {
        continue; // iが偶数の場合、以下の処理をスキップ
      }
      IO.print(i + " ");
    }
    IO.println("");
  }
}
