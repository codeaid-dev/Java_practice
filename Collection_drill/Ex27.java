import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;
import java.util.List;

public class Ex27 {
  public static void main(String[] args) {
    String s = IO.readln("入力>>");
    List<String> ss = List.of(s.split(""));
    Set<String> set = new HashSet<>(ss);
    Map<String,Integer> result = new HashMap<>();
    for (String c : set) {
      int count=0;
      for (String o : ss) {
        if (c.equals(o)) {
          count++;
        }
      }
      result.put(c,count);
    }
    IO.println(result.toString());
  }
}
