public class SwitchSample {
  public static void main(String[] args) {
    int val = 2;
    switch (val) {
      case 1 -> {
        IO.println("変数valは1");
      }
      case 2 -> {
        IO.println("変数valは2");
      }
      case 3 -> {
        IO.println("変数valは3");
      }
      default -> {
        IO.println("変数valは1,2,3のどれでもない");
      }
    }
  }
}
