import java.util.ArrayList;
import java.util.List;

public class Lambda15 {
  public static void main(String[] args) {
    List<String> names = new ArrayList<>();
    names.add("田中");
    names.add("佐藤");
    names.add("鈴木");
    // names.forEach(name -> System.out.println(name));
    names.forEach(System.out::println);
  }
}
