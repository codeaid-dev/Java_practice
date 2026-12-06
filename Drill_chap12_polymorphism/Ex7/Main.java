public class Main {
  void main() {
    Animal[] animals = {new Dog(), new Cat()};
    Animal animal = animals[new java.util.Random().nextInt(2)];
    if (animal instanceof Dog) {
      Dog dog = (Dog) animal;
      dog.bark();
    } else if (animal instanceof Cat) {
      Cat cat = (Cat) animal;
      cat.meow();
    }
  }
}
