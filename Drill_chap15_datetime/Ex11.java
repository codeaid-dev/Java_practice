void main() {
  String alphabet = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
  String question = "";
  while (question.length() < 10) {
    int index = new java.util.Random().nextInt(alphabet.length());
    char c = alphabet.charAt(index);
    question += c;
  }
  long start = System.currentTimeMillis();
  IO.println(question);
  String answer = IO.readln("入力 >>");
  if (answer.equals(question)) {
    long end = System.currentTimeMillis();
    IO.println("正解です：かかった時間は" + ((double)(end - start)/1000) + "秒でした");
  } else {
    IO.println("間違いです");
  }
}
