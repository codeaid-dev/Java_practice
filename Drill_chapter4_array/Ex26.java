void main() {
  String s = IO.readln("入力>>");
  String[] nums = s.split(",");
  int max=0;
  for (String num : nums) {
    if (max < Integer.parseInt(num)) {
      max = Integer.parseInt(num);
    }
  }
  IO.println("最大値は"+max+"です");
}
