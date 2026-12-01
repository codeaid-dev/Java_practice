import java.util.ArrayList;
import java.util.List;

public class Lambda6 {
  public static void main(String[] args) {
    List<Integer> numbers = new ArrayList<>();
    numbers.add(10);
    numbers.add(15);
    numbers.add(20);
    numbers.add(25);
    numbers.add(30);
    // List<Integer> copy = new ArrayList<>(numbers);
    // for (Integer num : copy) {
    //   if (num % 2 == 0) {
    //     numbers.remove(num);
    //   }
    // }
    numbers.removeIf(number -> number % 2 == 0);
    System.out.println(numbers);
  }
}
