import java.util.HashMap;
import java.util.Map;

void main() {
  Map<String,Integer> menu = new HashMap<>();
  menu.put("coffee",250);
  menu.put("tea",230);
  menu.put("milk",150);
  IO.println(menu.containsValue(230));
}
