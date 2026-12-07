public class Uranai {
  public static void main(String[] args) {
    String str = IO.readln("ENTER:占う　END:終了>");

    while (!str.equals("END")) {
      int r = new java.util.Random().nextInt(100);
      if (r >= 0 && r <= 9) {
        IO.println("おめでとう！大吉です！！");
      } else if (r >= 10 && r <= 29) {
        IO.println("残念です。大凶です。。。");
      } else if (r >= 30 && r <= 69) {
        IO.println("まぁまぁです。吉です。");
      } else {
        IO.println("ちょっといいことあるかも。中吉です。");
      }
      str = IO.readln("ENTER:占う　END:終了>");
    }
  }
}
