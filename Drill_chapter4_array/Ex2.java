import java.util.Arrays;

void main() {
  int len = Integer.parseInt(IO.readln("要素の数 >>"));
  int[] nums = new int[len];
  for (int i=0; i<len; i++) {
    nums[i] = Integer.parseInt(IO.readln("要素の値(整数) >>"));
  }
  IO.println(Arrays.toString(nums));
}
