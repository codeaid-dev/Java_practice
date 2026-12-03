public class Ex14 {
  public static void main(String[] args) {
    int turi = 1000-308;
    IO.println("500円玉は"+turi/500+"枚");
    turi -= turi/500*500;
    IO.println("100円玉は"+turi/100+"枚");
    turi -= turi/100*100;
    IO.println("50円玉は"+turi/50+"枚");
    turi -= turi/50*50;
    IO.println("10円玉は"+turi/10+"枚");
    turi -= turi/10*10;
    IO.println("5円玉は"+turi/5+"枚");
    turi -= turi/5*5;
    IO.println("1円玉は"+turi+"枚");
  }
}
