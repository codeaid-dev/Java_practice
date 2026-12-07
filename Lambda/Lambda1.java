public class Lambda1 {
  public static void main(String[] args) {
    // Runnable runnable = new Runnable() {
    //     @Override
    //     public void run() {
    //         IO.println("Hello Java");
    //     }
    // };
    Runnable runnable = () -> {
      IO.println("Hello Java");
    };
    runnable.run();
  }
}
