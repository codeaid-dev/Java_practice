void main() {
  String str = IO.readln("割り算を入力: ");
  String[] nums = str.split("/");
  divide(Double.parseDouble(nums[0].trim()), Double.parseDouble(nums[1].trim()));
}

public static void divide(double n1, double n2) {
  if (n2 == 0) {
    IO.println("0では割れません");
  } else {
    IO.println(n1 + "/" + n2 + "=" + (n1/n2));
  }
}
