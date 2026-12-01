import java.util.ArrayList;
import java.util.List;

public class Lambda8 {
  public static void main(String[] args) {
    List<Integer> numbers = new ArrayList<>();
    numbers.add(1);
    numbers.add(2);
    numbers.add(3);
    numbers.add(4);
    System.out.println(numbers);
    // for (int i=0; i<numbers.size(); i++) {
    //   numbers.set(i,numbers.get(i)*2);
    // }
    numbers.replaceAll(number -> number * 2);
    System.out.println(numbers);
  }
}
