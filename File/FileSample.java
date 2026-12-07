import java.io.File;
import java.util.Scanner;

public class FileSample {
  public static void main(String[] args) {
    IO.print("パス>>");
    String path = new Scanner(System.in).nextLine();
    File dir = new File(path);
    for (File f : dir.listFiles()) {
      if (f.isFile()) {
        IO.println(f.getName() + "（" + 
          f.length() + "バイト）");
      }
    }
  }
}
