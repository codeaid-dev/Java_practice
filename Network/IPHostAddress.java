import java.net.*;
import java.util.*;

public class IPHostAddress {
  public static void main(String[] args) {
    try {
      InetAddress inet  = InetAddress.getLocalHost();
      //InetAddress inet = InetAddress.getByName("xxx.xxx.xxx.xxx");

      String ip = inet.getHostAddress();
      IO.println("IP Address: " + ip);
      String hostname = inet.getHostName();
      IO.println("Host Name: " + hostname);
      IO.println("");

      } catch (Exception e) {
          IO.println("Unable to find address for " + e.getMessage());
          e.printStackTrace();
      }

      try {
        Enumeration <NetworkInterface> interfaceList;
        interfaceList = NetworkInterface.getNetworkInterfaces();
        while(interfaceList.hasMoreElements()){
          NetworkInterface nInterface = interfaceList.nextElement();
          IO.println("Interface " + nInterface.getName() + ": ");
          Enumeration <InetAddress> addrList = nInterface.getInetAddresses();
          if (!addrList.hasMoreElements()) continue;
          while(addrList.hasMoreElements()) {
            InetAddress address = addrList.nextElement();
            IO.print("\tAddress " + ((address instanceof Inet4Address ? "(IPv4)"
                                            : (address instanceof Inet6Address ? "(IPv6)" : "(?)"))));
            IO.println(": " + address.getHostAddress());
          }
        }
      } catch (SocketException se) {
        IO.println("Error getting network interfaces: " + se.getMessage());
        se.printStackTrace();
    }
  }
}
