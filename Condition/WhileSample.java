public class WhileSample {
  public static void main(String[] args) {
    int val = 0;
    while (val < 5) {
      IO.print(val + "-");
      val++;
    }
    IO.println("");
    do {
      IO.print(val + "-");
      val++;
    } while (val < 5);
    IO.println("");
  }
}
