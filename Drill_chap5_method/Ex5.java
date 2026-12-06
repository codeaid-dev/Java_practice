void main() {
  int[] nums = {2, 4, 6, 8, 10};
  IO.println("結果：" + sumArray(nums));
}

public static int sumArray(int[] array) {
  int sum = 0;
  for (int num : array) {
    sum += num;
  }
  return sum;
}
