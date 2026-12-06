public class Main {
  void main() {
    Animal[] animals = { new Dog(), new Cat() };
    for (Animal animal : animals) {
      animal.speak();
    }
  }
}
