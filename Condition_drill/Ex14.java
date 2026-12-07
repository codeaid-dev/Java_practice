public class Ex14 {
  public static void main(String[] args) {
    int total=0,cnt=0,num=0;
    do {
      num = Integer.parseInt(IO.readln("入力>>"));
      total += num;
      if (num != 0) cnt++;
    } while (num != 0);
    if (cnt != 0) {
      IO.println(cnt+"回入力・合計"+total+"・平均"+((double)total/cnt));
    }
  }
}
