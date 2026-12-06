public class Main {
  void main() {
//    Counter.increment();
//    Counter.increment();
//    Counter.increment();
    Counter c1 = new Counter();
    Counter c2 = new Counter();
    c1.increment();
    c1.increment();
    c2.increment();
    c2.increment();
    IO.println(Counter.count);
  }
}
