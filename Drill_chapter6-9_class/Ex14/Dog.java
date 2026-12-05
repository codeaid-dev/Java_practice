public class Dog {
  String name;
  public Dog(String name) {
    this.name = name;
  }
  public void bark() {
    IO.println("ワンワン");
  }
  public void bark(int times) {
    for (int i=0; i<times; i++) {
      IO.println("ワンワン");
    }
  }
}
