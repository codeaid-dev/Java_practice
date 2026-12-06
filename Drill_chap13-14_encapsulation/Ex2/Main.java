public class Main {
  void main() {
    Person person = new Person();
    IO.println("名前：" + person.getName() + " 年齢：" + person.getAge());
    person.setAge(25);
    person.setName("山田太郎");
    IO.println("名前：" + person.getName() + " 年齢：" + person.getAge());
  }
}
