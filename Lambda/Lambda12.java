import java.util.HashMap;
import java.util.Map;

public class Lambda12 {
  public static void main(String[] args) {
    Map<String, Integer> scores = new HashMap<>();
    scores.put("田中", 80);
    scores.put("佐藤", 90);
    scores.put("鈴木", 75);
    scores.replaceAll((name, score) -> score + 10);
    scores.forEach((name, score) ->
      System.out.println(name + "：" + score)
    );
  }
}
