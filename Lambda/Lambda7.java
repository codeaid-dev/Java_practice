import java.util.ArrayList;
import java.util.List;

public class Lambda7 {
  public static void main(String[] args) {
    List<Integer> numbers = new ArrayList<>();
    numbers.add(30);
    numbers.add(10);
    numbers.add(50);
    numbers.add(20);
    System.out.println(numbers);
    // for (int i=0; i<numbers.size(); i++) {
    //   for (int j=1; j<numbers.size(); j++) {
    //     if (numbers.get(j-1) > numbers.get(j)) {
    //       Integer n = numbers.get(j);
    //       numbers.set(j,numbers.get(j-1));
    //       numbers.set(j-1,n);
    //     }
    //   }
    // }
    numbers.sort((a, b) -> a - b);
    System.out.println(numbers);
  }
}
