import java.util.ArrayList;
import java.util.List;

void main() {
  String colors = "red,yellow,black,blue,white,green,pink";
  String[] cl = colors.split(",");
  List<String> result = new ArrayList<>();
  for (String c : cl) {
    if (c.length() > 4) {
      result.add(c);
    }
  }
  IO.println(result.toString());
}
