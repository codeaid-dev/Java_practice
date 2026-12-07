import java.util.LinkedHashMap;
import java.util.Map;

public class Ex20 {
  public static void main(String[] args) {
    String[] days = {"日","月","火","水","木","金","土"};
    Map<String,Double> week = new LinkedHashMap<>();
    for (String day : days) {
      double temp = Double.parseDouble(IO.readln(day+"曜日のデータを入力>>"));
      week.put(day,temp);
    }
    IO.println(week.toString());
    for (String day : week.keySet()) {
      week.put(day,0.0);
    }
    IO.println(week.toString());
  }
}
