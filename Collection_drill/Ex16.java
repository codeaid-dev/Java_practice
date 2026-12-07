import java.util.HashMap;
import java.util.Map;

public class Ex16 {
  public static void main(String[] args) {
    Map<String,Integer> samp = new HashMap<>();
    samp.put("hoge",250);
    samp.put("foo",300);
    samp.put("bar",120);
    IO.println(samp.toString());
    String key = IO.readln("追加key>>");
    Integer value  = Integer.parseInt(IO.readln("追加value>>"));
    samp.put(key,value);
    IO.println(samp.toString());
    key = IO.readln("削除key>>");
    samp.remove(key);
    IO.println(samp.toString());
  }
}
