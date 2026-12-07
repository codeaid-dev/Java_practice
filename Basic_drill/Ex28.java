public class Ex28 {
  public static void main(String[] args) {
    int n1 = Integer.parseInt(IO.readln("入力 >>"));
    int n2 = n1/3;
    int n3 = ((n1%3)/2)+n2;
    int n4 = ((n1%3)/2)+((n1%3)%2)+n2;
    IO.println(n2+"+"+n3+"+"+n4+"="+(n2+n3+n4));
  }
}
