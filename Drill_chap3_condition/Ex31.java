import java.util.Random;

void main() {
  int com = new Random().nextInt(20) + 1;
  int count = 0;
  while (true) {
    int you = Integer.parseInt(IO.readln("入力 >>"));
    count++;
    if (com > you) {
      IO.println("足りない");
    } else if (com < you) {
      IO.println("多い");
    } else {
      IO.println(count + "回目に当たり");
      break;
    }
    if (count == 4) {
      IO.println("4回ハズレなので終了:正解は" + com);
      break;
    }
  }
}
