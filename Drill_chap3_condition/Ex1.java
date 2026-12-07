void main() {
  int num = Integer.parseInt(IO.readln("天気を入力 >>"));
  if (num == 0) {
    IO.println("晴れです");
  } else if (num == 1) {
    IO.println("曇りです");
  } else if (num == 2) {
    IO.println("雨です");
  } else {
    IO.println("台風です");
  }
}
