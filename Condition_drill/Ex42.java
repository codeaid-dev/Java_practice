public class Ex42 {
  public static void main(String[] args) {
    int num = 7536;
    IO.println(num);
    String result = "";
    while (num > 0) {
      result += (num%10)+" ";
      num = num/10;
    }
    IO.println(result);
  }
}
