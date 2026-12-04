void main() {
  int[] nums = {10, 20, 30, 40};
  IO.println("結果：" + contains(nums, 30));
  IO.println("結果：" + contains(nums, 50));
}

public static boolean contains(int[] array, int value) {
  for (int num : array) {
    if (num == value) {
      return true;
    }
  }
  return false;
}
