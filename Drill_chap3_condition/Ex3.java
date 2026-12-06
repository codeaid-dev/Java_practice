void main() {
  int age = Integer.parseInt(IO.readln("年齢は？ >>"));
  if (age < 18) {
    System.out.println("未成年");
  } else {
    if (age >= 65 && age < 75) {
      System.out.println("前期高齢者");
    } else if (age >= 75) {
      System.out.println("後期高齢者");
    } else {
      System.out.println("成人");
    }
  }
}
