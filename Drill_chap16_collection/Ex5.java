import java.util.HashMap;
import java.util.Map;

void main() {
  int[] id = {26,41,28};
  Map<String, Map<String, Integer>> member = new HashMap<>();
  for (int i=0; i<id.length; i++) {
    Map<String, Integer> w = new HashMap<>();
    w.put("ID",id[i]);
    if (id[i] == 26)
      member.put("Takashi", w);
    else if (id[i] == 41)
      member.put("Tetsuo", w);
    else
      member.put("Akira", w);
  }
  IO.println(member.toString());
}
