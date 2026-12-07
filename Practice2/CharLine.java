public class CharLine {
  public static void main(String[] args) {
    String str = IO.readln("入力：");
    String[] nums = str.split(",");
    String result = "";
    for (String num : nums) {
      result += num + " ";
      int cnt = Integer.parseInt(num);
      for (int i=1; i<=cnt; i++) {
        if (i % 5 == 0) {
          result += "* ";
        } else {
          result += "*";
        }
      }
      result += "\n";
    }
    IO.println(result);
  }
}
