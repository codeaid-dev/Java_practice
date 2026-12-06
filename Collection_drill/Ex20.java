import java.util.LinkedHashMap;
import java.util.Map;

public class Ex20 {
  public static void main(String[] args) {
    String[] days = {"日","月","火","水","木","金","土"};
    Map<String,Double> week = new LinkedHashMap<>();
    for (String day : days) {
      System.out.print(day+"曜日のデータを入力>>");
      double temp = new java.util.Scanner(System.in).nextDouble();
      week.put(day,temp);
    }
    IO.println(week.toString());
    for (String day : week.keySet()) {
      week.put(day,0.0);
    }
    IO.println(week.toString());
  }
}
