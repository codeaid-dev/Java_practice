void main() {
  int num = 0;
  while (num <= 0) {
    num = Integer.parseInt(IO.readln("正の整数を入力してください："));
  }
  int count = 0;
  int temp = num;
  while (temp > 0) {
    temp /= 10;
    count++;
  }
  IO.println(num + "は" + count + "桁です。");
}
