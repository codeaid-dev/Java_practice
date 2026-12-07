public class Ex5 {
  public static void main(String[] args) {
    IO.print("1.5リットルのペットボトルの本数 >>");
    int num = new java.util.Scanner(System.in).nextInt();
    IO.println("1リットルのペットボトルは"+((int)(num*1.5))+"本です");
  }
}
