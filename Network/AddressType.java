import java.net.InetAddress;

public class AddressType {
  public static void main(String[] args) {
    try {
      InetAddress addr = InetAddress.getByName(args[0]);
      String hostname = addr.getHostName();
      String hostaddress = addr.getHostAddress();
      String str = (hostname.equals(hostaddress) ? "/"+hostaddress : hostname+"/"+hostaddress);
      if (addr.isAnyLocalAddress() || addr.isLoopbackAddress()) {
        IO.println(str + " is loopback address.");
      } else {
        IO.println(str + " is global address.");
      }
      if (addr.isMulticastAddress()) {
        IO.println(str + " is interface-local multicast address.");
      } else {
        IO.println(str + " is unicast address.");
      }
    } catch (Exception e) {
      IO.println("Could not resolut: "+args[0]);
    }
  }
}
