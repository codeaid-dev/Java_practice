void main() {
  int[] numbers = {10, 20, 30, 40, 50};
  int rotate = Integer.parseInt(IO.readln("ローテート数: "));
  // for (int r = 0; r < rotate; r++) {
  //   int first = numbers[0];
  //   for (int i = 1; i < numbers.length; i++) {
  //     numbers[i - 1] = numbers[i];
  //   }
  //   numbers[numbers.length - 1] = first;
  // }

  // 別の配列に作成する場合
  int[] nums = new int[numbers.length];
  for (int i = 0; i < numbers.length; i++) {
    nums[i] = numbers[(i+rotate)%5];
  }

  // IO.println("ローテートした配列: " + java.util.Arrays.toString(numbers));
  IO.println("ローテートした配列: " + java.util.Arrays.toString(nums));
}
