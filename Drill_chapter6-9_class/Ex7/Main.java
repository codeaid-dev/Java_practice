import com.example.utils.Counter;

public class Main {
  void main() {
    Counter counter = new Counter();
    for (int i = 0; i < 10; i++) {
      counter.increment();
    }
    for (int i = 0; i < 5; i++) {
      counter.decrement();
    }
    IO.println("結果：" + counter.getCount());
  }
}
