public class Main {
  void main() {
    VendingMachine vm = new VendingMachine("コーラ", 108);
    vm.displayStatus();
    for (int i = 0; i < 4; i++) {
      IO.println();
      int change = vm.buy(200);
      IO.println("お釣り：" + change + "円\n");
      vm.displayStatus();
    }
    IO.println();
    vm.addStock(1);
    IO.println();
    int change = vm.buy(200);
    IO.println("お釣り：" + change + "円\n");
    vm.displayStatus();
  }
}
