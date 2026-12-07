public class Main {
  public static void main(String[] args) {
    Season data = Season.SPRING;
    if (data == Season.SPRING) {
      IO.println("季節は春");
    }

    Season season = Season.SUMMER;

    switch (season) {
        case SPRING -> IO.println("桜の季節です");
        case SUMMER -> IO.println("海が綺麗な季節です");
        case AUTUMN -> IO.println("紅葉の季節です");
        case WINTER -> IO.println("雪が降る季節です");
    }
  }
}
