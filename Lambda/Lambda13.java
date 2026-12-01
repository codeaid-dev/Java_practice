import java.util.HashMap;
import java.util.Map;

public class Lambda13 {
  public static void main(String[] args) {
    Map<String, Integer> scores = new HashMap<>();
    scores.put("田中", 80);
    scores.computeIfAbsent("佐藤", name -> 90);
    System.out.println(scores);
    scores.computeIfPresent("田中",
      (name, score) -> score + 10
    );
    System.out.println(scores);
  }
}
