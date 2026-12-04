void main() {
  int[] nums = {1, 2, 3, 9, 5};
  IO.println("結果：" + findMax(nums));
}

public static int findMax(int[] array) {
  int max = array[0];
  for (int num : array) {
    if (num > max) {
      max = num;
    }
  }
  return max;
}
