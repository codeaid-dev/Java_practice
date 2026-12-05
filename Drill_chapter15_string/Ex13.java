void main() {
  String str1 = IO.readln("入力1 >>");
  String str2 = IO.readln("入力2 >>");
  IO.println("先頭からのインデックス：" + str1.indexOf(str2));
  IO.println("末尾からのインデックス：" + str1.lastIndexOf(str2));
}
