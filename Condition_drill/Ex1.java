public class Ex1 {
  public static void main(String[] args) {
    String input;
    int count = 1;
    do {
      input = IO.readln(count + "回目：文字を入力(quitで終了)>");
      IO.println(input);
      count++;
    } while (!input.equalsIgnoreCase("quit"));

    IO.println("終了しました。");
  }
}
