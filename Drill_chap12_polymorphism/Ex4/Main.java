public class Main {
  void main() {
    Movable[] mv = {new Car(), new Bike(), new Car(), new Bike(), new Bike()};
    for (Movable m : mv) {
      if (m instanceof Car) {
        IO.println("これはCar");
      } else if (m instanceof Bike) {
        IO.println("これはBike");
      }
    }
  }
}
