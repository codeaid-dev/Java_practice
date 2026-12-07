import java.util.Arrays;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class Ex9 {
  public static void main(String[] args) {
    IO.print("入力>>");
    String s = new java.util.Scanner(System.in).nextLine();
    String[] ss = s.split("");
    // Set<String> set = new HashSet<>(Arrays.asList(ss));
    Set<String> set = new HashSet<>(List.of(ss));
//    Set<String> set = new HashSet<>(Set.of(ss)); //重複する要素が存在するので使用できない(エラー)
    IO.println("種類数："+set.size());
  }
}
