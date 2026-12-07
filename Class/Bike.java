public class Bike implements Vehicle,Aircraft {
  public void run() {
    IO.println("ドッドッドッ");
  }
  public void fly() {
    IO.println("ブーン");
  }
  public static void main(String[] args) {
    Bike b = new Bike();
    b.run();
    b.fly();
  }
}
