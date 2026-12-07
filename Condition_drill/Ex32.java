public class Ex32 {
  public static void main(String[] args) {
    int n = Integer.parseInt(IO.readln("行数>>"));
    for (int i=1; i<=n; i++) {
        String result = "";
        for (int col=1; col<=i; col++) {
            result += col;
        }
        IO.println(result);
    }
  }
}
