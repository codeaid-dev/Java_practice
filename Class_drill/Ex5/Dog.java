public class Dog {
  private String name;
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
  public void setName(String name) {
    this.name = name;
  }
  public String getName() {
    return this.name;
  }
  @Override
  public String toString() {
    return "Dog{name='" + name + "'}";
  }
  public static void main(String[] args) {
    Dog g = new Dog("Jiro");
    IO.println(g.toString());
  }
}
