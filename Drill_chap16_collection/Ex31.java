import java.util.ArrayList;
import java.util.List;

void main() {
  String[] ss = {"a", "b", "c", "d", "", "f", "g", "", "h"};
  List<String> result = new ArrayList<>();
  for (String s : ss) {
    if (s.equals("")) {
      break;
    }
    result.add(s);
  }
  IO.println(result.toString());
}
