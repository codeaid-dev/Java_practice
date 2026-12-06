void main() {
  char[] data = {'L', 'E', 'V', 'E', 'L'};
  //char[] data = {'し', 'ん', 'ぶ', 'ん', 'し'};
  boolean result = true;
  for (int i = 0; i < data.length / 2; i++) {
    if (data[i] != data[data.length - 1 - i]) {
      result = false;
      break;
    }
  }
  if (result) IO.println("回文です");
  else IO.println("回文ではありません");
  //IO.println(result ? "回文です" : "回文ではありません");
}
