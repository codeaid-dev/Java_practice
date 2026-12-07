public class Ex47 {
  public static void main(String[] args) {
    for (int i=1; i<=10; i++) {
      int dice1 = new java.util.Random().nextInt(6)+1;
      int dice2 = new java.util.Random().nextInt(6)+1;
      IO.println(i+"回目："+dice1+","+dice2);
      if (dice1 == dice2) {
        if (dice1%2 == 0) {
          IO.println("大当たり");
        } else {
          IO.println("当たり");
        }
        break;
      }
    }
  }
}
