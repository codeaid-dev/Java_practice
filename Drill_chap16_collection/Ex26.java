import java.util.HashMap;
import java.util.Map;

void main() {
  int N = Integer.parseInt(IO.readln("入力>>"));
  Map<Integer,Integer> result = new HashMap<>();
  for (int i=1; i<=N; i++) {
    result.put(i, i*i);
  }
  IO.println(result.toString());
}
