public class Practice11 {
  public static void main(String[] args) {
    int len = Integer.parseInt(IO.readln("要素の数 >>"));
    int[] nums = new int[len];
    for (int i=0; i<len; i++) {
      nums[i] = Integer.parseInt(IO.readln("要素の値 >>"));
    }
    for (int i=len-1; i>=0; i--) {
      IO.print(nums[i]+" ");
    }
    IO.println("");
  }
}
