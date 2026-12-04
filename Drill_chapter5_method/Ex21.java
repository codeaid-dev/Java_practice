import java.util.Arrays;

void main() {
  int[] nums = {8, 12, 5, 27, 3, 15, 33, 45};
  reverse(nums);
  IO.println("結果：" + Arrays.toString(nums));
}

public static void reverse(int[] arr) {
  int i = 0;
  for (int j = arr.length-1; j >= arr.length/2; j--) {
    int n = arr[i];
    arr[i] = arr[j];
    arr[j] = n;
    i++;
  }
}
