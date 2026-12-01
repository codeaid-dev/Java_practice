import java.util.HashSet;
import java.util.Set;

public class Lambda10 {
  public static void main(String[] args) {
    Set<String> fruits = new HashSet<>();
    fruits.add("りんご");
    fruits.add("みかん");
    fruits.add("桃");
    fruits.add("ぶどう");
    fruits.removeIf(fruit -> fruit.length() < 3);
    System.out.println(fruits);
  }
}
