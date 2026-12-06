import java.util.HashMap;
import java.util.Map;

void main() {
  Map<String,String> map = new HashMap<>(Map.of("c1","red","c2","Green","c3","","c4","Blue"));
  Map<String,String> result = new HashMap<>();
  for (String key : map.keySet()) {
    if (!map.get(key).equals("")) {
      result.put(key,map.get(key));
    }
  }
  IO.println(result.toString());
}
