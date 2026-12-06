void main() {
  String[] weeks = {"日曜日","月曜日","火曜日","水曜日","木曜日","金曜日","土曜日"};
  int num = Integer.parseInt(IO.readln("7月何日？"));
  IO.println(weeks[num % 7]);
}
