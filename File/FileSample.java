import java.io.File;

public class FileSample {
  public static void main(String[] args) {
    String path = IO.readln("パス>>");
    File dir = new File(path);
    for (File f : dir.listFiles()) {
      if (f.isFile()) {
        IO.println(f.getName() + "（" + 
          f.length() + "バイト）");
      }
    }
  }
}
