void main() {
  int[] nums = new int[3];
  for (int i = 0; i < nums.length; i++) {
    int n = new java.util.Random().nextInt(9)+1;
    nums[i] = n;
  }
  int in = Integer.parseInt(IO.readln("数字を入力: "));
  boolean find = false;
  for (int i = 0; i < nums.length; i++) {
    if (nums[i] == in) {
      find = true;
      break;
    }
  }
  IO.println(java.util.Arrays.toString(nums));
  if (find) IO.println("含まれています");
  else IO.println("含まれていません");
}
