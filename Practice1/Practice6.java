public class Practice6 {
  public static void main(String[] args) {
    for (int i=1; i<=30; i++) {
      if (i%3==0 && i%5==0) {
        IO.print("FizzBuzz ");
      } else if (i%3==0) {
        IO.print("Fizz ");
      } else if (i%5==0) {
        IO.print("Buzz ");
      } else {
        IO.print(i+" ");
      }
    }
    IO.println("");
  }
}
