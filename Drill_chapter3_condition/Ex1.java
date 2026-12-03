void main() {
  int num = Integer.parseInt(IO.readln("天気を入力 >>"));
  if (num == 0) {
    System.out.println("晴れです");
  } else if (num == 1) {
    System.out.println("曇りです");
  } else if (num == 2) {
    System.out.println("雨です");
  } else {
    System.out.println("台風です");
  }
}
