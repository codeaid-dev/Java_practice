public class Ex15 {
  public static void main(String[] args) {
    IO.print("金額 >>");
    int price = new java.util.Scanner(System.in).nextInt();
    IO.println("10000円札は"+price/10000+"枚");
    price -= price/10000*10000;
    IO.println("5000円札は"+price/5000+"枚");
    price -= price/5000*5000;
    IO.println("1000円札は"+price/1000+"枚");
    price -= price/1000*1000;
    IO.println("500円玉は"+price/500+"枚");
    price -= price/500*500;
    IO.println("100円玉は"+price/100+"枚");
    price -= price/100*100;
    IO.println("50円玉は"+price/50+"枚");
    price -= price/50*50;
    IO.println("10円玉は"+price/10+"枚");
    price -= price/10*10;
    IO.println("5円玉は"+price/5+"枚");
    price -= price/5*5;
    IO.println("1円玉は"+price+"枚");
  }
}
