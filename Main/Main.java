import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
  public static void main(String[] args) {
    String kb;

    try {
      InputStreamReader isr = new InputStreamReader(System.in);
      BufferedReader br = new BufferedReader(isr);
  
      IO.print("Input: ");
      kb = br.readLine();
      while(!kb.equals("")) {
        IO.println(kb);
        IO.print("Input: ");
        kb = br.readLine();
      }
      IO.println("end of input");
    } catch(IOException e) {
      IO.println("error ! " + e.getMessage());
    }
  }
}