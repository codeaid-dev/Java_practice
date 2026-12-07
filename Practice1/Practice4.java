public class Practice4 {
  public static void main(String[] args) {
    IO.print("年齢 >>");
    int age = new java.util.Scanner(System.in).nextInt();
    if (age < 20) {
      if (age >= 1 && age <= 6) {
        IO.println("幼児");
      } else if (age >= 7 && age <= 15) {
        IO.println("未成年（義務教育対象）");
      } else {
        IO.println("未成年");
      }
    } else if (age >= 65) {
      if (age >= 75) {
        IO.println("後期高齢者");
      } else {
        IO.println("高齢者");
      }
    } else {
        IO.println("成人");
    }
  }
}
