import java.util.HashSet;
import java.util.Set;

public class Lambda9 {
  public static void main(String[] args) {
    Set<String> fruits = new HashSet<>();
  fruits.add("りんご");
  fruits.add("みかん");
  fruits.add("ぶどう");
  fruits.forEach(fruit -> System.out.println(fruit));
  }
}
