public class Ex68 {
  public static void main(String[] args) {
    int ele=0;
    while (ele < 2 || ele > 5) {
      IO.print("問題数: ");
      ele = new java.util.Scanner(System.in).nextInt();
    }
    for (int i = 0; i < ele; i++) {
      int num1 = new java.util.Random().nextInt(9)+1;
      int num2 = new java.util.Random().nextInt(9)+1;
      int res = num1 + num2;
      IO.println(num1 + " + ? = " + res);
      IO.print("解答: ");
      int answer = new java.util.Scanner(System.in).nextInt();
      if (answer == num2) {
        IO.println("正解");
      } else {
        IO.println("不正解(正解:" + num2 + ")");
      }
    }
  }
}
