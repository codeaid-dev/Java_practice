public class Pig extends Animal{
  public Pig(String name) {
    super(name);
  }
  @Override
  public void speak() {
    IO.println("ぶーぶー");
  }
  public void sounds() {
    IO.println("ぶひー");
  }
}
