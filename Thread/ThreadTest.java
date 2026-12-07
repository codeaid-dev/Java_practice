public class ThreadTest implements Runnable{
  public void run() {
    String threadName = Thread.currentThread().getName();
    IO.println("スレッド" + threadName + "で動いてます");
  }
}
