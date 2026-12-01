import java.util.function.Consumer;

public class Lambda4 {
  public static void main(String[] args) {
    Consumer<String> consumer = name -> {
      System.out.println("こんにちは、" + name + "さん");
    };
    consumer.accept("田中");
    consumer.accept("佐藤");
  }
}
