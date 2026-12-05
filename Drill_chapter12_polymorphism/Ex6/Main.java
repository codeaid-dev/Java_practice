public class Main {
  void main() {
    Switch mySwitch = new Switch();
    Command lightOn = new LightOn();
    Command lightOff = new LightOff();

    mySwitch.executeCommand(lightOn);
    mySwitch.executeCommand(lightOff);
  }
}
