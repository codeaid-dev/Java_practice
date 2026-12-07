public class Main {
  public static void main(String[] args) {
    TrafficLight light1 = TrafficLight.RED;
    TrafficLight light2 = TrafficLight.YELLOW;
    TrafficLight light3 = TrafficLight.GREEN;

    IO.println(light1+":"+light1.getMessage());
    IO.println(light2+":"+light2.getMessage());
    IO.println(light3+":"+light3.getMessage());
  }
}
