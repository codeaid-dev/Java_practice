import java.util.HashMap;
import java.util.Map;

public class Ex16 {
  public static void main(String[] args) {
    Map<String,Integer> samp = new HashMap<>();
    samp.put("hoge",250);
    samp.put("foo",300);
    samp.put("bar",120);
    IO.println(samp.toString());
    IO.print("追加key>>");
    String key = new java.util.Scanner(System.in).nextLine();
    IO.print("追加value>>");
    Integer value  = new java.util.Scanner(System.in).nextInt();
    samp.put(key,value);
    IO.println(samp.toString());
    IO.print("削除key>>");
    key = new java.util.Scanner(System.in).nextLine();
    samp.remove(key);
    IO.println(samp.toString());
  }
}
