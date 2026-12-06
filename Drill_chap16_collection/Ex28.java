import java.util.HashMap;
import java.util.Map;

void main() {
  char[] keys = {'a','b','c'};
  int[] values = {1,2,3};
  Map<Character,Integer> result = new HashMap<>();
  for (int i=0; i<keys.length; i++) {
    result.put(keys[i],values[i]);
  }
  IO.println(result.toString());
}
