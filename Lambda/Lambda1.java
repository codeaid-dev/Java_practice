public class Lambda1 {
  public static void main(String[] args) {
    // Runnable runnable = new Runnable() {
    //     @Override
    //     public void run() {
    //         System.out.println("Hello Java");
    //     }
    // };
    Runnable runnable = () -> {
      System.out.println("Hello Java");
    };
    runnable.run();
  }
}
