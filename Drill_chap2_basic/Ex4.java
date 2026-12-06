void main() {
  String in = IO.readln("1.5リットルのペットボトルの本数 >>");
  int num = Integer.parseInt(in);
  IO.println("1リットルのペットボトルは"+((int)(num*1.5))+"本です");
}
