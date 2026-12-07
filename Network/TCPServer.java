import java.net.*;
import java.io.*;

public class TCPServer {
  public static void main(String[] args) {
    ServerSocket server = null;
    Socket socket = null;
    try {
      int port = Integer.parseInt(args[0]);
      server = new ServerSocket(port);
      IO.println("sever start...");
      socket = server.accept();

      IO.println("client: "+socket.getInetAddress().getLocalHost()+" access successed");
      //IO.println("client: "+socket.getInetAddress().getHostName()+" access successed");
      IO.println("client:access successed");

      InputStream is = socket.getInputStream();
      OutputStream os = socket.getOutputStream();

      BufferedReader br = new BufferedReader(new InputStreamReader(is));
      String str = br.readLine();
      IO.println("from client: " + str);
      //while (str != null) {
        //IO.println("from client: " + str);
        //str = br.readLine();
      //}

      BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(os));
      bw.write(str + "\n");
      bw.flush();
      IO.println("to client: " + str);

    } catch(Exception e) {
      e.printStackTrace();
      IO.println("Socket error.");
    } finally {
      try {
        socket.close();
        server.close();
      } catch(IOException ioe) {
        ioe.printStackTrace();
        IO.println("close error.");
      }
    }

  }
}
