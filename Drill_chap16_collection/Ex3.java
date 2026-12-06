import java.util.ArrayList;
import java.util.List;

void main() {
  int[] nums = {1,2,3,4,5};
  List<List<Integer>> result = new ArrayList<>();
  for (int n : nums) {
    List<Integer> w = new ArrayList<>();
    w.add(n);
    w.add(n*n);
    result.add(w);
  }
  IO.println(result.toString());
}
