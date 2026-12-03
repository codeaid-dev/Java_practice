void main() {
  int age = Integer.parseInt(IO.readln("年齢は？ >>"));
  if (age < 18) {
    IO.println("未成年");
  } else {
    IO.println("成人");
  }
}
