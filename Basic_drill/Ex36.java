public class Ex36 {
  public static void main(String[] args) {
    String[] seasons = {"冬", "春", "夏", "秋"};
    IO.print("1~12で月を入力>>");
    int month = new java.util.Scanner(System.in).nextInt();
    IO.println(month+"月は、"+seasons[month/3%4]+"です");
  }
}
