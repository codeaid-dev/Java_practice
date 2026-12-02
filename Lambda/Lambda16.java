import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Lambda16 {
  public static void main(String[] args) {
    // 学生の名前と点数を登録
    Map<String, Integer> scores = new HashMap<>();
    scores.put("田中", 75);
    scores.put("佐藤", 90);
    scores.put("鈴木", 65);
    scores.put("山田", 85);
    scores.put("高橋", 95);
    // ① 全学生の点数を表示
    System.out.println("【全学生】");
    scores.forEach((name, score) ->
      System.out.println(name + "：" + score + "点")
    );
    // ② 80点以上の学生を抽出
    System.out.println("\n【80点以上】");
    scores.forEach((name, score) -> {
      if (score >= 80) {
        System.out.println(name + "：" + score + "点");
      }
    });
    // ③ 全学生の点数を5点加算
    scores.replaceAll((name, score) -> score + 5);
    // ④ MapからListに変換
    List<Map.Entry<String, Integer>> list =
      new ArrayList<>(scores.entrySet());
    // ⑤ 点数の高い順に並べ替え
    list.sort(
      (a, b) -> Integer.compare(b.getValue(),a.getValue())
    );
    // ⑥ 並べ替えた結果を表示
    System.out.println("\n【加点後・点数順】");
    list.forEach(entry ->
      System.out.println(
        entry.getKey() + "：" +
        entry.getValue() + "点"
      )
    );
  }
}
