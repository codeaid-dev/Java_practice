void main() {
  String str1 = IO.readln("入力1 >>");
  String str2 = IO.readln("入力2 >>");
  if (str1.contains(str2)) {
    IO.println("含まれています");
  } else {
    IO.println("含まれていません");
  }
}
