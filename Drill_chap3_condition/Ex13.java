void main() {
  int month = Integer.parseInt(IO.readln("月を入力："));
  switch (month) {
    case 3,4,5 -> {
      IO.println("春です");
    }
    case 6,7,8 -> {
      IO.println("夏です");
    }
    case 9,10,11 -> {
      IO.println("秋です");
    }
    case 12,1,2 -> {
      IO.println("冬です");
    }
    default -> {
      IO.println("1〜12の数字を入力してください");
    }
  }
}
