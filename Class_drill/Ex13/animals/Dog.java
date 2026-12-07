package animals;

public class Dog extends Animal implements Playable, Trainable {
  public Dog(String name) {
    super(name);
  }
  @Override
  public void speak() {
    IO.println("ワンワン");
  }
  @Override
  public void play() {
    IO.println("遊んでいます");
  }
  @Override
  public void train() {
    IO.println("トレーニング中");
  }
  public static void main(String[] args) {
    Dog g = new Dog("Jiro");
    g.train();
  }
}
