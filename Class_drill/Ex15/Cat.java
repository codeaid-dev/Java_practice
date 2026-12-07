public class Cat extends Animal{
  public Cat(String name) {
    super(name);
  }
  @Override
  public void speak() {
    IO.println("にゃーにゃー");
  }
  public void meow() {
    IO.println("にゃーん");
  }
}
