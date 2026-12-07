import java.util.HashMap;
import java.util.Map;

public class Ex36 {
  public static void main(String[] args) {
    String s = IO.readln("入力>>");
    String[] ss = s.split(",");
    Map<Integer,Integer> result = new HashMap<>();
    for (String n : ss) {
      int num = Integer.parseInt(n);
      int value = num*num;
      if (value%3 == 0 || value%5 == 0) {
        result.put(num,value);
      }
    }
    IO.println(result.toString());
  }
}
