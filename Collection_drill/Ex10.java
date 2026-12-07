import java.util.HashMap;
import java.util.Map;

public class Ex10 {
  public static void main(String[] args) {
    String s = IO.readln("入力>>");
    Map<String,String> map = new HashMap<>();
    map.put("front", s.substring(0,s.length()/2));
    map.put("behind", s.substring(s.length()/2));
    IO.println(map.toString());
  }
}
