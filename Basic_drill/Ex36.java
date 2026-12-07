public class Ex36 {
  public static void main(String[] args) {
    String[] seasons = {"冬", "春", "夏", "秋"};
    int month = Integer.parseInt(IO.readln("1~12で月を入力>>"));
    IO.println(month+"月は、"+seasons[month/3%4]+"です");
  }
}
