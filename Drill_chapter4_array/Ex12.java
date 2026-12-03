void main() {
    int[] data = new int[5];
    for (int i = 0; i < data.length; i++) {
      data[i] = new java.util.Random().nextInt(5)+1;
    }
    int num = Integer.parseInt(IO.readln("判定する値: "));
    boolean found = false;
    for (int n : data) {
      if (n == num) {
        found = true;
        break;
      }
    }
    IO.println(java.util.Arrays.toString(data));
    if (found) IO.println("含まれています");
    else IO.println("含まれていません");
//    IO.println(found ? "含まれています" : "含まれていません");
}
