void main() {
  Vehicle[] vehicles = {new Car(), new Bike()};
  for (Vehicle v : vehicles) {
    v.run();
  }
}

interface Vehicle {
  void run();
}

class Car implements Vehicle {
  public void run() {
    IO.println("ビューン");
  }
}

class Bike implements Vehicle {
  public void run() {
    IO.println("ドッドッドッ");
  }
}
