public class Dog extends Animal{
  public Dog(String name) {
    super(name);
  }
  @Override
  public void speak() {
    IO.println("ワンワン");
  }
  public void bark() {
    IO.println("ワォーン");
  }
}
