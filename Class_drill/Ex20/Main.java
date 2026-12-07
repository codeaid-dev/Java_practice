import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    int price = 10000;
    String[] members = {"yamada","tanaka","suzuki","sato"};
    MemberRank[] ranks = {MemberRank.BRONZE,MemberRank.GOLD,MemberRank.PLATINUM,MemberRank.SILVER};
    IO.print("入力>>");
    String member = new Scanner(System.in).nextLine();
    MemberRank rank = MemberRank.BRONZE;
    for (int i=0; i<members.length; i++) {
      if (members[i].equals(member)) {
        rank = ranks[i];
      }
    }
    IO.println("会員名：" + member);
    IO.println("会員ランク：" + rank);
    IO.println("購入金額：" + price + "円");
    IO.println("割引率：" + rank.getDiscountRate() + "%");
    IO.println("割引後の金額：" + rank.calculatePrice(price) + "円");
  }
}
