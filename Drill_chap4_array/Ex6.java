void main() {
  int[] nums = {1,5,20,30,4,9,18};
  int total=0;
  for (int num : nums) {
    if (num > 5) {
      total += num;
    }
  }
  IO.println(total);
}
