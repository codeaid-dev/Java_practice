public class Ex33 {
  public static void main(String[] args) {
    String[] eto = {"子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥" };
    int year = Integer.parseInt(IO.readln("西暦>>"));
    IO.println("西暦"+year+"年は、"+eto[(year+8)%eto.length]+"年です");
  }
}
