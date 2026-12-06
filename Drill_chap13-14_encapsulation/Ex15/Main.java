public class Main {
  void main() {
    Player p1 = new Player("P1", 80);
    Player p2 = new Player("P2", 70);
    Player p3 = new Player("P3", 100);
    Player p4 = new Player("P4", 60);
    Player p5 = new Player("P5", 90);
    IO.println("平均スコア："+Player.getAverageScore());

    Player p6 = new Player("P6", 75);
  }
}
