import java.util.ArrayList;
import java.util.List;

void main() {
  ArrayList<String> colors = new ArrayList<>(List.of("red","green","blue","white","black","orange"));
  String s = IO.readln("入力>>");
  colors.remove(s);
  IO.println(colors.toString());
}
