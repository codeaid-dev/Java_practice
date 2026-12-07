public class Ex35 {
  public static void main(String[] args) {
    Integer[] nums = {56,102,83,7,25,110};
    java.util.Arrays.sort(nums);
    IO.println(java.util.Arrays.toString(nums));
    java.util.Arrays.sort(nums,java.util.Comparator.reverseOrder());
    IO.println(java.util.Arrays.toString(nums));

  }
}
