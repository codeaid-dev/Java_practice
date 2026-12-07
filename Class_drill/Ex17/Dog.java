public class Dog {
  String name;
  public Dog(String name) {
    this.name = name;
  }
  public void bark() {
    IO.println(name + "が吠えています");
  }
  public String getName() {
    return name;
  }
}
