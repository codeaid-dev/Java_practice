public class Main {
  void main() {
    Movable[] mv = {new Car(), new Bike()};
    for (Movable m : mv) {
      m.move();
    }
  }
}
