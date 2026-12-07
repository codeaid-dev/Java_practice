import java.util.HashMap;
import java.util.Map;

public class MapSample {
  public static void main(String[] args) {
    String[] sweets = {"ケーキ", "プリン", "アイス", "チョコレート"};
    Map<Integer, String> map = new HashMap<Integer, String>();
    for (int i=0; i<sweets.length; i++) {
      map.put(i+1, sweets[i]);
    }
    IO.println("map: "+map);
    IO.println("map values: "+map.values());
    for (String val : map.values()) {
      IO.print(val + " ");
    }
    IO.println("");
    IO.println("map keys: "+map.keySet());
    for (int key : map.keySet()) {
      IO.println(key + ":" + map.get(key));
    }
    IO.println("map size: "+map.size());
  }
}
