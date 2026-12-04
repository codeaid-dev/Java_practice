void main() {
  int input = Integer.parseInt(IO.readln("秒を入力: "));
  IO.println(formatTime(input));
}

public static String formatTime(int seconds) {
  int hour = seconds / 3600;
  int min = (seconds % 3600) / 60;
  int sec = seconds % 60;
  return String.format("%02d:%02d:%02d", hour, min, sec);
}
