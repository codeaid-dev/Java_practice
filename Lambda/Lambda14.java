import java.util.HashMap;
import java.util.Map;

public class Lambda14 {
  public static void main(String[] args) {
    Map<String, Integer> scores = new HashMap<>();
    scores.merge("田中", 80, (oldValue, newValue) -> oldValue + newValue);
    scores.merge("田中", 20, (oldValue, newValue) -> oldValue + newValue);
    System.out.println(scores);
  }
}
