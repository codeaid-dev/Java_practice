public class Ex32 {
  public static void main(String[] args) {
    IO.print("行数>>");
    int n = new java.util.Scanner(System.in).nextInt();
    for (int i=1; i<=n; i++) {
        String result = "";
        for (int col=1; col<=i; col++) {
            result += col;
        }
        IO.println(result);
    }
  }
}
