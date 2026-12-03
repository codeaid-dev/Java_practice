void main() {
  int row = Integer.parseInt(IO.readln("行数 >>"));
  int col = Integer.parseInt(IO.readln("列数 >>"));
  String res = "";
  for (int i = 0; i < row; i++) {
    for (int j = 0; j < col; j++) {
      res += "●";
    }
    res += "\n";
  }
  IO.print(res);
}
