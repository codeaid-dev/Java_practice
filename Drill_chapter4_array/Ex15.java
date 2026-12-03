void main() {
  int[][][] nums = {{{10}},{{20}},{{300},{400},{5000,6000},{500}},{{30}},{{40}}};
  nums[2][2][0] = 0;
  IO.println(java.util.Arrays.deepToString(nums));
}
