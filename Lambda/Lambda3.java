import java.util.function.Consumer;

public class Lambda3 {
  public static void main(String[] args) {
    Consumer<String> consumer = new Consumer<>() {
      @Override
      public void accept(String name) {
        System.out.println("こんにちは、" + name + "さん");
      }
    };
    consumer.accept("田中");
    consumer.accept("佐藤");
  }
}
