void main() {
  int age = Integer.parseInt(IO.readln("年齢は？ >>"));
  if (age < 18) {
    IO.println("未成年");
  } else {
    if (age >= 65 && age < 75) {
      IO.println("前期高齢者");
    } else if (age >= 75) {
      IO.println("後期高齢者");
    } else {
      IO.println("成人");
    }
  }
}
