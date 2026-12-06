import utilities.Dice;

public class Main {
  void main() {
    Dice dice = new Dice(1,10);
    int r = dice.roll();
    if (r == 1) {
      IO.println("結果：大吉");
    } else if (r >= 2 && r <= 4) {
      IO.println("結果：中吉");
    } else if (r >= 5 && r <= 8) {
      IO.println("結果：吉");
    } else {
      IO.println("結果：凶");
    }
  }
}
