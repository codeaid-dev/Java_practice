import java.util.ArrayList;
import java.util.List;

void main() {
  List<Integer> nums = new ArrayList<>(List.of(1,2,3,4,5,6,7,8,9,10));
  List<Integer> result = new ArrayList<>();
  for (Integer n : nums) {
    if (n%2 == 0) {
      result.add(n);
    }
  }
  IO.println(result.toString());
}
