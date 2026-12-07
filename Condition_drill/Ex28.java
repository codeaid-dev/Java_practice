public class Ex28 {
  public static void main(String[] args) {
    IO.print("入力>>");
    String s = new java.util.Scanner(System.in).nextLine();
    String[] nums = s.split(",");
    int max=Integer.parseInt(nums[0]);
    for (String num : nums) {
      if (max < Integer.parseInt(num)) {
        max = Integer.parseInt(num);
      }
    }
    IO.println("最大値は"+max+"です");
  }
}
